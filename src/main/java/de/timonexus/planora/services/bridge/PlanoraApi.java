package de.timonexus.planora.services.bridge;

import de.timonexus.planora.services.ModelServices.AbzeichenService_TB;
import de.timonexus.planora.services.ModelServices.ThemenkategorieService_TB;

public class PlanoraApi {
    
    // attributes
    private final AbzeichenService_TB abzeichenService;
    private final ThemenkategorieService_TB themenkategorieService;

    // constructor
    public PlanoraApi(){
        this.abzeichenService = new AbzeichenService_TB();
        this.themenkategorieService = new ThemenkategorieService_TB();
    }

    public void register(BridgeService nBridge){
        nBridge.registerRequest("abzeichen.save", data -> this.abzeichenService.save(data));
        nBridge.registerRequest("abzeichen.update", data -> this.abzeichenService.save(data));
        nBridge.registerRequest("abzeichen.loadAll", data -> this.abzeichenService.loadAll());
        nBridge.registerRequest("abzeichen.delete", data -> this.abzeichenService.delete(data));

        nBridge.registerRequest("themenkategorien.save", data -> this.themenkategorieService.save(data));
        nBridge.registerRequest("themenkategorien.update", data -> this.themenkategorieService.save(data));
        nBridge.registerRequest("themenkategorien.loadAll", data -> this.themenkategorieService.loadAll());
        nBridge.registerRequest("themenkategorien.delete", data -> this.themenkategorieService.delete(data));
    }
}