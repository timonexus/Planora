package de.timonexus.planora.application;

import de.timonexus.planora.application.interfaces.Application_TB;

public class PlanoraApplication_TB implements Application_TB{
    
    public boolean startApplication() {
        System.out.println("Application is started!");
        return true;
    }

    public boolean prepareApplication(){
        System.out.println("Application is prepared!");
        return true;
    }
}
