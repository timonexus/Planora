package de.timonexus.planora.services.bridge;

import java.util.Map;

@FunctionalInterface
public interface BridgeHandler {
    Object handle(Map<String, Object> nData) throws Exception;
}