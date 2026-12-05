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
        this.frame.minimize();

        return true;
    }

    public boolean maximizeFrame() {
        this.frame.maximize();
        return true;
    }

    public FrameComponentService getHeaderService() {
        return this.frameHeaderService;
    }
    
}
