package de.timonexus.planora.services.bridge;

import java.util.Map;

public class PlanoraApi {
    
    // attributes
    //private final Repository dienste;

    // constructor
    public PlanoraApi(){
        //this.dienste = new DienstRepository();
    }

    public void register(BridgeService nBridge){
        //nBridge.registerRequest("dienste.list", null);

        nBridge.registerRequest(
            "dienste.list",
            data -> {
                System.out.println("[PlanoraApi] dienste.list aufgerufen");

                return Map.of(
                    "message", "Planora API funktioniert!",
                    "dienste", java.util.List.of()
                );
            }
        );
    }
}