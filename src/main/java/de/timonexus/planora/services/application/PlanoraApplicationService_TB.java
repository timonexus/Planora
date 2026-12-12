package de.timonexus.planora.services.application;

import de.timonexus.planora.application.PlanoraApplication_TB;
import de.timonexus.planora.application.interfaces.Application_TB;
import de.timonexus.planora.services.interfaces.Service_TB;
import de.timonexus.planora.services.interfaces.application.ApplicationService_TB;

public class PlanoraApplicationService_TB implements ApplicationService_TB, Service_TB{

    // attributes
    private final Application_TB application;

    // constructor
    public PlanoraApplicationService_TB(){
        this.application = new PlanoraApplication_TB();
    }

    public boolean startApplication() {
        this.application.prepareApplication();
        return this.application.startApplication();
    }
    
}
