package de.timonexus.planora.services.frame;

import java.awt.BorderLayout;

import de.timonexus.planora.frame.PlanoraFrame_TB;
import de.timonexus.planora.services.abstractClasses.frame.FrameServiceAbstract;
import de.timonexus.planora.services.frame.header.PlanoraFrameHeaderService_TB;

public class PlanoraFrameService_TB extends FrameServiceAbstract{

    // attributes
    private final PlanoraFrameHeaderService_TB frameHeader;

    // constructor
    public PlanoraFrameService_TB(){
        super(new PlanoraFrame_TB());

        this.frameHeader = new PlanoraFrameHeaderService_TB(this);
    }

    @Override
    public void prepareFrame() {
        this.frame.prepareFrame();
        this.frame.addComponent(this.frameHeader.getJComponent(), BorderLayout.NORTH);
    }

    @Override
    public void openFrame() {
        this.frame.openFrame();
    }

    @Override
    public void closeFrame() {
        this.frame.closeFrame();
    }
    
}
