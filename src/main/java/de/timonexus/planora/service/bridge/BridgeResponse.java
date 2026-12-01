package de.timonexus.planora.service.bridge;

import com.google.gson.JsonElement;
import com.google.gson.JsonNull;

public class BridgeResponse {

    // Attributes
    private final boolean success;
    private final JsonElement data;
    private final Error error;

    // Constructor
    private BridgeResponse(
        boolean nSuccess,
        JsonElement nData,
        Error nError
    ) {
        this.success = nSuccess;
        this.data = nData;
        this.error = nError;
    }

    // Create successful response
    public static BridgeResponse success(JsonElement data) {
        return new BridgeResponse(
            true,
            data != null ? data : JsonNull.INSTANCE,
            null
        );
    }

    // Create error response
    public static BridgeResponse error(
        String code,
        String message
    ) {
        return new BridgeResponse(
            false,
            null,
            new Error(code, message)
        );
    }

    // Error
    private static class Error {

        private final String code;
        private final String message;

        private Error(String nCode, String nMessage) {
            this.code = nCode;
            this.message = nMessage;
        }
    }
}