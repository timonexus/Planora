package de.timonexus.planora.services.abstractClasses.frame;

import java.awt.Point;

import de.timonexus.planora.frame.interfaces.Frame_TB;
import de.timonexus.planora.services.interfaces.frame.FrameService_TB;

public abstract class FrameServiceAbstract implements FrameService_TB{
    
    // attributes
    protected final Frame_TB frame;

    // constructor
    public FrameServiceAbstract(Frame_TB nFrame){
        this.frame = nFrame;
    }

    public void minimizeFrame() {
        this.frame.minimize();
    }
    public void maximizeFrame(){
        this.frame.maximize();
    }

    public boolean isMaximized() {
        return this.frame.isMaximized();
    }
    public Point getLocation() {
        return this.frame.getLocation();
    }
    public void setLocation(Point nPoint) {
        this.frame.setLocation(nPoint);
    }

    public Frame_TB getFrame() {
        return this.frame;
    }
}
