package de.timonexus.planora.services.frame.header;

import java.awt.BorderLayout;
import java.awt.Point;

import javax.swing.JComponent;
import javax.swing.border.Border;

import de.timonexus.planora.frame.header.PlanoraFrameHeader_TB;
import de.timonexus.planora.services.frame.header.buttons.PlanoraFrameHeaderBBService_TB;
import de.timonexus.planora.services.interfaces.frame.FrameService_TB;
import de.timonexus.planora.services.interfaces.frame.UIComponentService_TB;

public class PlanoraFrameHeaderService_TB implements UIComponentService_TB{

    // attributes
    private final PlanoraFrameHeader_TB frameHeader;
    private final FrameService_TB frameService;
    private final PlanoraFrameHeaderBBService_TB frameHeaderButtonBoxService;

    // constructor
    public PlanoraFrameHeaderService_TB(FrameService_TB nFrameService){
        this.frameService = nFrameService;
        this.frameHeader = new PlanoraFrameHeader_TB(this);

        this.frameHeaderButtonBoxService = new PlanoraFrameHeaderBBService_TB(this, nFrameService);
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
        this.frameHeader.addComponent(this.frameHeaderButtonBoxService.getJComponent(), BorderLayout.WEST);
        return (JComponent) this.frameHeader;
    }

    public void setBorder(Border nBorder){
        this.frameHeader.setBorder(nBorder);
    }
    
}
