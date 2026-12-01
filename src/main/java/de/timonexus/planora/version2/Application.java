package de.timonexus.planora.version2;

import de.timonexus.planora.version2.services.interfaces.ApplicationService;

public class Application {

    // attributes
    private final ApplicationService applicationService;

    // constructor
    public Application(ApplicationService nApplicationService){
        this.applicationService = nApplicationService;
    }

    public boolean startApplication(){
        return this.applicationService.startApplication();
    }
}
