package de.timonexus.planora.version2.services.frame.header;

import java.awt.BorderLayout;
import java.awt.Point;

import javax.swing.border.Border;

import de.timonexus.planora.version2.frame.FrameComponent;
import de.timonexus.planora.version2.frame.header.FrameHeader;
import de.timonexus.planora.version2.services.frame.header.buttons.PlanoraButtonBoxService;
import de.timonexus.planora.version2.services.interfaces.FrameComponentService;
import de.timonexus.planora.version2.services.interfaces.FrameService;

public class PlanoraFrameHeaderService implements FrameComponentService{

    // attributes
    private final FrameComponent frameHeader;
    private final FrameService frameService;

    private final PlanoraButtonBoxService buttonBoxService;

    // constructor
    public PlanoraFrameHeaderService(FrameService nFrameService){
        this.frameService = nFrameService;
        this.frameHeader = new FrameHeader(this);

        this.buttonBoxService = new PlanoraButtonBoxService(this, this.frameService);
    }

    public boolean refresh() {
        return true;
    }

    public FrameComponent getFrameComponent() {
        this.frameHeader.prepareComponent();
        this.frameHeader.addComponent(this.buttonBoxService.getFrameComponent(), BorderLayout.WEST);
        return this.frameHeader;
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

    public void setBorder(Border nBorder) {
        this.frameHeader.setBorder(nBorder);
    };

    public void executeHoverAction() {}
    public void removeHoverEffect() {}

    public PlanoraButtonBoxService getButtonBoxService(){
        return this.buttonBoxService;
    }
    
}
