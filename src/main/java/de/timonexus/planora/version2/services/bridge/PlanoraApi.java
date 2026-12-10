package de.timonexus.planora.version2.services.bridge;

import de.timonexus.planora.version2.Repositorys.DienstRepository;
import de.timonexus.planora.version2.Repositorys.Repository;

public class PlanoraApi {
    
    // attributes
    private final Repository dienste;

    // constructor
    public PlanoraApi(){
        this.dienste = new DienstRepository();
    }

    public void register(BridgeService nBridge){
        nBridge.registerRequest("dienste.list", data -> this.dienste.loadAll(0));
    }
}
