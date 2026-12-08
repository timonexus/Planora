package de.timonexus.planora.version2.services.bridge;

import java.util.Map;

@FunctionalInterface 
public interface BridgeHandler {
    
    Object handle(Map<String, Object> data) throws Exception;
    
}