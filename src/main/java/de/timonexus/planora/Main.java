package de.timonexus.planora;

import de.timonexus.planora.services.application.PlanoraApplicationService_TB;
import de.timonexus.planora.services.interfaces.application.ApplicationService_TB;

public class Main{
    public static void main(String[] args){
        ApplicationService_TB applicationService = new PlanoraApplicationService_TB();

        applicationService.startApplication();
    }
}