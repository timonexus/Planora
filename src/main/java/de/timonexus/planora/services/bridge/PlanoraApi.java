package de.timonexus.planora.services.bridge;

import de.timonexus.planora.services.ModelServices.AbzeichenService_TB;

public class PlanoraApi {
    
    // attributes
    private final AbzeichenService_TB abzeichenService;

    // constructor
    public PlanoraApi(){
        this.abzeichenService = new AbzeichenService_TB();
    }

    public void register(BridgeService nBridge){
        nBridge.registerRequest("abzeichen.save", data -> this.abzeichenService.save(data));
        nBridge.registerRequest("abzeichen.update", data -> this.abzeichenService.save(data));
        nBridge.registerRequest("abzeichen.loadAll", data -> this.abzeichenService.loadAll());
        nBridge.registerRequest("abzeichen.delete", data -> this.abzeichenService.delete(data));
    }
}