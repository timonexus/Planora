package de.timonexus.planora.version2.services.frame.header.buttons;

import java.awt.Dimension;
import java.awt.Point;

import javax.swing.BorderFactory;
import javax.swing.border.Border;

import de.timonexus.planora.version2.frame.FrameComponent;
import de.timonexus.planora.version2.frame.header.buttons.ButtonBox;
import de.timonexus.planora.version2.services.frame.header.buttons.button.PlanoraButtonCloseService;
import de.timonexus.planora.version2.services.frame.header.buttons.button.PlanoraButtonMaximizeService;
import de.timonexus.planora.version2.services.frame.header.buttons.button.PlanoraButtonMinimizeService;
import de.timonexus.planora.version2.services.interfaces.ButtonService;
import de.timonexus.planora.version2.services.interfaces.FrameComponentService;
import de.timonexus.planora.version2.services.interfaces.FrameService;

public class PlanoraButtonBoxService implements FrameComponentService{

    // attributes
    private final FrameComponent buttonBox;

    private final FrameComponentService headerService;

    private final ButtonService buttonClose;
    private final ButtonService buttonMinimize;
    private final ButtonService buttonMaximize;

    // constructor
    public PlanoraButtonBoxService(FrameComponentService nHeaderService, FrameService nFrameService){
        this.headerService = nHeaderService;
        this.buttonBox = new ButtonBox(this);

        this.buttonClose = new PlanoraButtonCloseService(nFrameService);
        this.buttonMinimize = new PlanoraButtonMinimizeService(nFrameService);
        this.buttonMaximize = new PlanoraButtonMaximizeService(nFrameService);
        this.buttonBox.addComponent(this.buttonClose.getFrameComponent(), null);
        this.buttonBox.addComponent(this.buttonMinimize.getFrameComponent(), null);
        this.buttonBox.addComponent(this.buttonMaximize.getFrameComponent(), null);
    }

    public boolean refresh() {
        this.buttonClose.refresh();
        this.buttonMaximize.refresh();
        this.buttonMinimize.refresh();

        this.buttonBox.refresh();
        return true;
    }

    public FrameComponent getFrameComponent() {
        this.buttonBox.prepareComponent();
        return this.buttonBox;
    }

    public boolean frameIsMaximized() {
        throw new UnsupportedOperationException("Unimplemented method 'frameIsMaximized'");
    }
    public Point getFrameLocation() {
        throw new UnsupportedOperationException("Unimplemented method 'getFrameLocation'");
    }
    public void setFrameLocation(Point nPoint) {
        throw new UnsupportedOperationException("Unimplemented method 'setFrameLocation'");
    }

    public void setBorder(Border nBorder) {
        this.buttonBox.setBorder(nBorder);
    }

    public void executeHoverAction() {
        this.buttonBox.setSize(new Dimension(80, 0));
        this.buttonBox.activateBorder(1);
        this.headerService.setBorder(BorderFactory.createEmptyBorder(5, 20, 5, 20));
        this.buttonClose.setRadius(16);
        this.buttonMaximize.setRadius(16);
        this.buttonMinimize.setRadius(16);
        this.refresh();
    }

    public void removeHoverEffect(){
        this.buttonBox.setSize(new Dimension(60, 0));
        this.buttonBox.activateBorder(0);
        this.headerService.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        this.buttonClose.setRadius(10);
        this.buttonMinimize.setRadius(10);
        this.buttonMaximize.setRadius(10);
        this.refresh();
    }
    
}
