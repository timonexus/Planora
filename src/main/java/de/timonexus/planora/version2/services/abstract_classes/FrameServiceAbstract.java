package de.timonexus.planora.version2.services.abstract_classes;

import java.awt.Point;

import de.timonexus.planora.version2.frame.Frame;
import de.timonexus.planora.version2.frame.FrameComponent;
import de.timonexus.planora.version2.services.interfaces.FrameService;

public abstract class FrameServiceAbstract implements FrameService{
    
    // attributes
    protected final Frame frame;

    // constructor
    public FrameServiceAbstract(Frame nFrame){
        this.frame = nFrame;
    }

    public Frame getFrame() {
        return this.frame;
    }

    public boolean openFrame() {
        return this.frame.openFrame();
    }

    public boolean closeFrame(){
        return this.frame.closeFrame();
    }

    public void addComponent(FrameComponent nFrameComponent, String nBorderLayoutPosition) {
        this.frame.addComponent(nFrameComponent, nBorderLayoutPosition);
        this.frame.refresh();
    }

    public void prepareFrame() {
        this.frame.prepareFrame();
    }

    public Point getLocation() {
        return this.frame.getLocation();
    }
    public void setLocation(Point nPoint) {
        this.frame.setLocation(nPoint);
    }
    public boolean isMaximized() {
        return this.frame.isMaximized();
    }
}
