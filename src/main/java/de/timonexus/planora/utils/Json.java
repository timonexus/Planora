package de.timonexus.planora.utils;

import java.lang.reflect.Method;
import java.lang.reflect.RecordComponent;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Minimal JSON reader/writer (no external dependencies).
 *
 * parse():     object -> Map, array -> List, number -> Long or Double,
 *              string -> String, boolean -> Boolean, null -> null
 * stringify(): Map, Iterable, arrays, records, CharSequence, Number, Boolean, null
 */
public final class Json {

    private final String text;
    private int position;

    private Json(String nText) {
        this.text = nText;
    }

    // ---------------------------------------------------------------- parse

    public static Object parse(String text) {
        if (text == null) {
            throw new IllegalArgumentException("JSON text is null.");
        }

        Json parser = new Json(text);
        parser.skipWhitespace();

        Object value = parser.readValue();

        parser.skipWhitespace();

        if (parser.position != text.length()) {
            throw parser.error("Unexpected content after JSON value");
        }

        return value;
    }

    private Object readValue() {
        char c = peek();

        switch (c) {
            case '{':
                return readObject();
            case '[':
                return readArray();
            case '"':
                return readString();
            case 't':
                expect("true");
                return Boolean.TRUE;
            case 'f':
                expect("false");
                return Boolean.FALSE;
            case 'n':
                expect("null");
                return null;
            default:
                if (c == '-' || (c >= '0' && c <= '9')) {
                    return readNumber();
                }
                throw error("Unexpected character '" + c + "'");
        }
    }

    private Map<String, Object> readObject() {
        Map<String, Object> result = new LinkedHashMap<>();

        this.position++; // {
        skipWhitespace();

        if (peek() == '}') {
            this.position++;
            return result;
        }

        while (true) {
            skipWhitespace();

            if (peek() != '"') {
                throw error("Object key must be a string");
            }

            String key = readString();

            skipWhitespace();
            consume(':');
            skipWhitespace();

            result.put(key, readValue());

            skipWhitespace();

            char c = peek();

            if (c == ',') {
                this.position++;
                continue;
            }

            if (c == '}') {
                this.position++;
                return result;
            }

            throw error("Expected ',' or '}'");
        }
    }

    private List<Object> readArray() {
        List<Object> result = new ArrayList<>();

        this.position++; // [
        skipWhitespace();

        if (peek() == ']') {
            this.position++;
            return result;
        }

        while (true) {
            skipWhitespace();
            result.add(readValue());
            skipWhitespace();

            char c = peek();

            if (c == ',') {
                this.position++;
                continue;
            }

            if (c == ']') {
                this.position++;
                return result;
            }

            throw error("Expected ',' or ']'");
        }
    }

    private String readString() {
        StringBuilder builder = new StringBuilder();

        this.position++; // opening quote

        while (true) {
            if (this.position >= this.text.length()) {
                throw error("Unterminated string");
            }

            char c = this.text.charAt(this.position++);

            if (c == '"') {
                return builder.toString();
            }

            if (c != '\\') {
                builder.append(c);
                continue;
            }

            if (this.position >= this.text.length()) {
                throw error("Unterminated escape sequence");
            }

            char escape = this.text.charAt(this.position++);

            switch (escape) {
                case '"':
                    builder.append('"');
                    break;
                case '\\':
                    builder.append('\\');
                    break;
                case '/':
                    builder.append('/');
                    break;
                case 'b':
                    builder.append('\b');
                    break;
                case 'f':
                    builder.append('\f');
                    break;
                case 'n':
                    builder.append('\n');
                    break;
                case 'r':
                    builder.append('\r');
                    break;
                case 't':
                    builder.append('\t');
                    break;
                case 'u':
                    if (this.position + 4 > this.text.length()) {
                        throw error("Invalid unicode escape");
                    }
                    try {
                        builder.append((char) Integer.parseInt(
                            this.text.substring(this.position, this.position + 4), 16));
                    } catch (NumberFormatException e) {
                        throw error("Invalid unicode escape");
                    }
                    this.position += 4;
                    break;
                default:
                    throw error("Invalid escape '\\" + escape + "'");
            }
        }
    }

    private static void writeObject(StringBuilder builder, Object value) {
        builder.append('{');

        Method[] methods = value.getClass().getMethods();

        boolean first = true;

        for (Method method : methods) {

            if (method.getParameterCount() != 0) {
                continue;
            }

            if (method.getDeclaringClass() == Object.class) {
                continue;
            }

            String methodName = method.getName();

            if (!methodName.startsWith("get") || methodName.equals("getClass")) {
                continue;
            }

            String propertyName = Character.toLowerCase(methodName.charAt(3))
                    + methodName.substring(4);

            try {
                Object propertyValue = method.invoke(value);

                if (!first) {
                    builder.append(',');
                }

                first = false;

                writeString(builder, propertyName);
                builder.append(':');

                write(builder, propertyValue);

            } catch (ReflectiveOperationException e) {
                throw new IllegalStateException(
                        "Cannot read property " + propertyName, e
                );
            }
        }

        builder.append('}');
    }

    private Number readNumber() {
        int start = this.position;
        boolean decimal = false;

        if (peek() == '-') {
            this.position++;
        }

        while (this.position < this.text.length()) {
            char c = this.text.charAt(this.position);

            if (c >= '0' && c <= '9') {
                this.position++;
            } else if (c == '.' || c == 'e' || c == 'E' || c == '+' || c == '-') {
                decimal = true;
                this.position++;
            } else {
                break;
            }
        }

        String number = this.text.substring(start, this.position);

        try {
            if (decimal) {
                return Double.valueOf(number);
            }

            return Long.valueOf(number);
        } catch (NumberFormatException e) {
            throw error("Invalid number '" + number + "'");
        }
    }

    private void expect(String word) {
        if (!this.text.startsWith(word, this.position)) {
            throw error("Unexpected token");
        }

        this.position += word.length();
    }

    private void consume(char expected) {
        if (peek() != expected) {
            throw error("Expected '" + expected + "'");
        }

        this.position++;
    }

    private char peek() {
        if (this.position >= this.text.length()) {
            throw error("Unexpected end of JSON");
        }

        return this.text.charAt(this.position);
    }

    private void skipWhitespace() {
        while (this.position < this.text.length()
                && Character.isWhitespace(this.text.charAt(this.position))) {
            this.position++;
        }
    }

    private IllegalArgumentException error(String message) {
        return new IllegalArgumentException(message + " at position " + this.position + ".");
    }

    // ------------------------------------------------------------ stringify

    public static String stringify(Object value) {
        StringBuilder builder = new StringBuilder();
        write(builder, value);
        return builder.toString();
    }

    private static void write(StringBuilder builder, Object value) {
        if (value == null) {
            builder.append("null");
        } else if (value instanceof CharSequence sequence) {
            writeString(builder, sequence.toString());
        } else if (value instanceof Boolean || value instanceof Integer || value instanceof Long
                || value instanceof Short || value instanceof Byte) {
            builder.append(value);
        } else if (value instanceof Number number) {
            double d = number.doubleValue();

            if (Double.isNaN(d) || Double.isInfinite(d)) {
                builder.append("null");
            } else {
                builder.append(number);
            }
        } else if (value instanceof Map<?, ?> map) {
            builder.append('{');

            boolean first = true;

            for (Map.Entry<?, ?> entry : map.entrySet()) {
                if (!first) {
                    builder.append(',');
                }

                first = false;
                writeString(builder, String.valueOf(entry.getKey()));
                builder.append(':');
                write(builder, entry.getValue());
            }

            builder.append('}');
        } else if (value instanceof Iterable<?> iterable) {
            builder.append('[');

            boolean first = true;

            for (Object item : iterable) {
                if (!first) {
                    builder.append(',');
                }

                first = false;
                write(builder, item);
            }

            builder.append(']');
        } else if (value instanceof Object[] array) {
            write(builder, Arrays.asList(array));
        } else if (value.getClass().isRecord()) {
            builder.append('{');

            boolean first = true;

            for (RecordComponent component : value.getClass().getRecordComponents()) {
                if (!first) {
                    builder.append(',');
                }

                first = false;
                writeString(builder, component.getName());
                builder.append(':');

                try {
                    Method accessor = component.getAccessor();
                    accessor.setAccessible(true);
                    write(builder, accessor.invoke(value));
                } catch (ReflectiveOperationException e) {
                    throw new IllegalStateException(
                        "Cannot read record component " + component.getName(), e);
                }
            }

            builder.append('}');
        } else {
            writeObject(builder, value);
        }
    }

    private static void writeString(StringBuilder builder, String value) {
        builder.append('"');

        for (int i = 0; i < value.length(); i++) {
            char c = value.charAt(i);

            switch (c) {
                case '"':
                    builder.append("\\\"");
                    break;
                case '\\':
                    builder.append("\\\\");
                    break;
                case '\n':
                    builder.append("\\n");
                    break;
                case '\r':
                    builder.append("\\r");
                    break;
                case '\t':
                    builder.append("\\t");
                    break;
                case '\b':
                    builder.append("\\b");
                    break;
                case '\f':
                    builder.append("\\f");
                    break;
                default:
                    if (c < 0x20 || c == '\u2028' || c == '\u2029') {
                        builder.append(String.format("\\u%04x", (int) c));
                    } else {
                        builder.append(c);
                    }
            }
        }

        builder.append('"');
    }
}
