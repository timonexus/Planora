package de.timonexus.planora.services.ModelServices;

import java.util.LinkedHashMap;
import java.util.Map;

public interface ModelService_TB {
    
    Object save(Map<String, Object> nData) throws Exception;
    Object[] loadAll() throws Exception;
    Object delete(Map<String, Object> nData) throws Exception;

    default Map<String, Object> idResponse(int nID){
        Map<String, Object> response = new LinkedHashMap<>();
        response.put("id", nID);
        return response;
    }

    default String text(Map<String, Object> nData, String nKey){
        return nData.get(nKey) instanceof String value ? value.trim() : "";
    }

    default int number(Map<String, Object> nData, String nKey, int nFallback){
        return nData.get(nKey) instanceof Number value ? value.intValue() : nFallback;
    }
}
