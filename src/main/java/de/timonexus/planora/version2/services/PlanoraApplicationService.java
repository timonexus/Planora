package de.timonexus.planora.version2.services;

import de.timonexus.planora.version2.services.frame.PlanoraFrameService;
import de.timonexus.planora.version2.services.interfaces.ApplicationService;
import de.timonexus.planora.version2.services.interfaces.FrameService;

public class PlanoraApplicationService implements ApplicationService{

    // attributes
    private final FrameService frameService;

    // constructor
    public PlanoraApplicationService(){
        this.frameService = new PlanoraFrameService();
    }

    public boolean startApplication() {
        this.frameService.prepareFrame();
        return this.frameService.openFrame();
    }
    
}
