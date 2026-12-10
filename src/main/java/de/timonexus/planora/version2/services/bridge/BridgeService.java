package de.timonexus.planora.version2.services.bridge;

import java.sql.SQLException;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

import de.timonexus.planora.utils.Json;

public class BridgeService {
    
    // attributes
    private final Map<String, BridgeHandler> requestHandlers;

    // constructor
    public BridgeService(){
        this.requestHandlers = new HashMap<>();

        registerRequest("system.ping", data -> "pong");
    }

public void registerRequest(String action, BridgeHandler handler){

    if(action == null || action.isBlank())
        throw new IllegalArgumentException("Action must not be empty");

    if(handler == null)
        throw new IllegalArgumentException("Request handler must not be null.");

    if(this.requestHandlers.putIfAbsent(action, handler) != null)
        throw new IllegalArgumentException("Action is already registered: " + action);

    System.out.println("[BridgeService] Registered action: " + action);
}

    @SuppressWarnings("unchecked")
    public String handleRequest(String nRequest){
        Object root;

        try {
            root = Json.parse(nRequest);
        } catch (IllegalArgumentException e) {
            return error("INVALID_REQUEST", "Die Anfrage ist kein gültiges JSON.");
        }

        if (!(root instanceof Map<?, ?> requestObject)) {
            return error("INVALID_REQUEST", "Die Anfrage muss ein JSON-Objekt sein.");
        }

        if (!(requestObject.get("action") instanceof String action)) {
            return error("INVALID_ACTION", "Die Anfrage enthält keine gültige Aktion.");
        }

        Map<String, Object> data = new LinkedHashMap<>();

        Object dataElement = requestObject.get("data");

        if (dataElement != null) {
            if (!(dataElement instanceof Map<?, ?>)) {
                return error("INVALID_DATA", "Die Anfragedaten müssen ein JSON-Objekt sein.");
            }

            data = (Map<String, Object>) dataElement;
        }

        BridgeHandler handler = this.requestHandlers.get(action);

        if (handler == null) {
            return error("UNKNOWN_ACTION", "Unbekannte Aktion: " + action);
        }

        try {
            return success(handler.handle(data));

        } catch (BridgeException e) {
            return error(e.getCode(), e.getMessage());

        } catch (SQLException e) {
            e.printStackTrace();
            return error("DATABASE_ERROR", "Datenbankfehler: " + e.getMessage());

        } catch (Exception e) {
            e.printStackTrace();
            return error("INTERNAL_ERROR", "Ein interner Fehler ist aufgetreten.");
        }
    }

    private String success(Object data){
        Map<String, Object> response = new LinkedHashMap<>();

        response.put("succes", true);
        response.put("data", data);

        return Json.stringify(response);
    }

    private String error(String nCode, String nMessage){
        Map<String, Object> error = new LinkedHashMap<>();
        error.put("code", nCode);
        error.put("message", nMessage);

        Map<String, Object> response = new LinkedHashMap<>();
        response.put("success", false);
        response.put("error", error);

        return Json.stringify(response);
    }
}
