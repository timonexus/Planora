package de.timonexus.planora.version2.services.frame;

import java.awt.BorderLayout;

import de.timonexus.planora.version2.frame.PlanoraFrame;
import de.timonexus.planora.version2.services.abstract_classes.FrameServiceAbstract;
import de.timonexus.planora.version2.services.frame.header.PlanoraFrameHeaderService;
import de.timonexus.planora.version2.services.interfaces.FrameComponentService;

public class PlanoraFrameService extends FrameServiceAbstract{

    // attributes
    private final FrameComponentService frameHeaderService;

    // constructor
    public PlanoraFrameService(){
        super(new PlanoraFrame());
        this.prepareFrame();
        this.frameHeaderService = new PlanoraFrameHeaderService(this);
        this.addParts();
    }

    private void addParts(){
        this.addComponent(this.frameHeaderService.getFrameComponent(), BorderLayout.NORTH);
    }

    public boolean minimizeFrame() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'minimizeFrame'");
    }

    public boolean maximizeFrame() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'maximizeFrame'");
    }
    
}
