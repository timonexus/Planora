package de.timonexus.planora.version2.services.bridge;

public class BridgeException extends RuntimeException{
    
    // attributes
    private final String code;

    // cosntructor
    public BridgeException(String nCode, String nMessage){
        super(nMessage);
        this.code = nCode;
    }

    // getter
    public String getCode() {
        return code;
    }
}
