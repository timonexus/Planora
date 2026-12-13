package de.timonexus.planora.services.application;

import de.timonexus.planora.application.PlanoraApplication_TB;
import de.timonexus.planora.application.interfaces.Application_TB;
import de.timonexus.planora.database.DatabaseInitializer;
import de.timonexus.planora.services.interfaces.Service_TB;
import de.timonexus.planora.services.interfaces.application.ApplicationService_TB;

public class PlanoraApplicationService_TB implements ApplicationService_TB, Service_TB{

    // attributes
    private final Application_TB application;
    private final DatabaseInitializer databaseInitializer;

    // constructor
    public PlanoraApplicationService_TB(){
        this.application = new PlanoraApplication_TB();
        this.databaseInitializer = new DatabaseInitializer();
    }

    private void prepareApplication() {
        try {
            databaseInitializer.initialize();
        } catch (Exception e) {
            System.err.println(
                "[ERROR] Failed to initialize database correctly."
            );
            e.printStackTrace();
        }
    }

    public boolean startApplication() {
        this.prepareApplication();
        this.application.prepareApplication();
        return this.application.startApplication();
    }
    
}
