package de.timonexus.planora;

import de.timonexus.planora.version2.Application;
import de.timonexus.planora.version2.services.PlanoraApplicationService;

public class Main{
    public static void main(String[] args){
        Application application = new Application(new PlanoraApplicationService());
        System.out.println(application.startApplication());
    }
}