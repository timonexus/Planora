package de.timonexus.planora.services.frame.header;

import java.awt.Point;

import javax.swing.JComponent;

import de.timonexus.planora.frame.header.PlanoraFrameHeader_TB;
import de.timonexus.planora.frame.interfaces.UIComponent_TB;
import de.timonexus.planora.services.interfaces.frame.FrameService_TB;
import de.timonexus.planora.services.interfaces.frame.UIComponentService_TB;

public class PlanoraFrameHeaderService_TB implements UIComponentService_TB{

    // attributes
    private final UIComponent_TB frameHeader;
    private final FrameService_TB frameService;

    // constructor
    public PlanoraFrameHeaderService_TB(FrameService_TB nFrameService){
        this.frameService = nFrameService;
        this.frameHeader = new PlanoraFrameHeader_TB(this);
    }

    public boolean frameIsMaximized(){
        return this.frameService.isMaximized();
    }

    public Point getFrameLocation(){
        return this.frameService.getLocation();
    }
    public void setFrameLocation(Point nPoint){
        this.frameService.setLocation(nPoint);
    }

    public void refresh() {
        this.frameHeader.refresh();
    }

    public JComponent getJComponent() {
        this.frameHeader.skinComponent();
        return (JComponent) this.frameHeader;
    }
    
}
