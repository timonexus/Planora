package de.timonexus.planora.application;

import de.timonexus.planora.application.interfaces.Application_TB;
import de.timonexus.planora.services.frame.PlanoraFrameService_TB;

public class PlanoraApplication_TB implements Application_TB{

    // Attributes
    private final PlanoraFrameService_TB frameService;

    // constructor
    public PlanoraApplication_TB(){
        this.frameService = new PlanoraFrameService_TB();
    }
    
    public boolean startApplication() {
        this.frameService.openFrame();
        return true;
    }

    public boolean prepareApplication(){
        this.frameService.prepareFrame();
        return true;
    }
}
