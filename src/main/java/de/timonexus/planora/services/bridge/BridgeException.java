package de.timonexus.planora.services.bridge;

public class BridgeException extends RuntimeException{
    
    // attributes
    private final String code;

    // constructor
    public BridgeException(String nCode, String nMessage){
        super(nMessage);
        this.code = nCode;
    }

    // getter
    public String getCode(){
        return this.code;
    }
}
