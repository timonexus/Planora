package de.timonexus.planora.service.bridge;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

public class BridgeService {

    // Attributes
    private final Gson gson;
    private final Map<String, Function<JsonObject, JsonElement>> requestHandlers;

    // Constructor
    public BridgeService() {
        this.gson = new Gson();
        this.requestHandlers = new HashMap<>();

        registerRequest(
            "system.ping",
            data -> gson.toJsonTree("pong")
        );
    }

    // Register request
    public void registerRequest(
        String action,
        Function<JsonObject, JsonElement> handler
    ) {
        if (action == null || action.isBlank()) {
            throw new IllegalArgumentException(
                "Action must not be empty."
            );
        }

        if (handler == null) {
            throw new IllegalArgumentException(
                "Request handler must not be null."
            );
        }

        if (this.requestHandlers.putIfAbsent(action, handler) != null) {
            throw new IllegalArgumentException(
                "Action is already registered: " + action
            );
        }
    }

    // Handle request
    public String handleRequest(String request) {

        try {
            JsonElement root = JsonParser.parseString(request);

            if (!root.isJsonObject()) {
                return serializeResponse(
                    BridgeResponse.error(
                        "INVALID_REQUEST",
                        "Request must be a JSON object."
                    )
                );
            }

            JsonObject requestObject = root.getAsJsonObject();

            if (!requestObject.has("action")
                    || !requestObject.get("action").isJsonPrimitive()
                    || !requestObject.getAsJsonPrimitive("action").isString()) {

                return serializeResponse(
                    BridgeResponse.error(
                        "INVALID_ACTION",
                        "Request must contain a valid action."
                    )
                );
            }

            String action = requestObject.get("action").getAsString();

            JsonObject data = new JsonObject();

            if (requestObject.has("data")) {

                JsonElement dataElement = requestObject.get("data");

                if (!dataElement.isJsonObject()) {
                    return serializeResponse(
                        BridgeResponse.error(
                            "INVALID_DATA",
                            "Request data must be a JSON object."
                        )
                    );
                }

                data = dataElement.getAsJsonObject();
            }

            Function<JsonObject, JsonElement> handler =
                this.requestHandlers.get(action);

            if (handler == null) {
                return serializeResponse(
                    BridgeResponse.error(
                        "UNKNOWN_ACTION",
                        "Unknown action: " + action
                    )
                );
            }

            JsonElement result = handler.apply(data);

            return serializeResponse(
                BridgeResponse.success(
                    result != null ? result : JsonNull.INSTANCE
                )
            );

        } catch (Exception e) {

            e.printStackTrace();

            return serializeResponse(
                BridgeResponse.error(
                    "INTERNAL_ERROR",
                    "An internal error occurred."
                )
            );
        }
    }

    // Serialize response
    private String serializeResponse(BridgeResponse response) {
        return this.gson.toJson(response);
    }
}