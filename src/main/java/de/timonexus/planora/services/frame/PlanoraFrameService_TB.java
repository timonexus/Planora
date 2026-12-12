package de.timonexus.planora.services.frame;

import de.timonexus.planora.frame.PlanoraFrame_TB;
import de.timonexus.planora.services.abstractClasses.frame.FrameServiceAbstract;

public class PlanoraFrameService_TB extends FrameServiceAbstract{

    // constructor
    public PlanoraFrameService_TB(){
        super(new PlanoraFrame_TB());
    }

    @Override
    public void prepareFrame() {
        this.frame.prepareFrame();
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
