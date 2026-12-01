package de.timonexus.planora.version2.services;

import de.timonexus.planora.version2.frame.PlanoraFrame;
import de.timonexus.planora.version2.services.abstract_classes.FrameServiceAbstract;

public class PlanoraFrameService extends FrameServiceAbstract{

    // constructor
    public PlanoraFrameService(){
        super(new PlanoraFrame());
    }

    @Override
    public boolean minimizeFrame() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'minimizeFrame'");
    }

    @Override
    public boolean maximizeFrame() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'maximizeFrame'");
    }
    
}
