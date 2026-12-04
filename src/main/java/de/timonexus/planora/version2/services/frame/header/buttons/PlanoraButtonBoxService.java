package de.timonexus.planora.version2.services.frame.header.buttons;

import java.awt.Dimension;
import java.awt.Point;

import javax.swing.BorderFactory;
import javax.swing.border.Border;

import de.timonexus.planora.utils.enums.Colors;
import de.timonexus.planora.version2.frame.FrameComponent;
import de.timonexus.planora.version2.frame.header.buttons.Button;
import de.timonexus.planora.version2.frame.header.buttons.ButtonBox;
import de.timonexus.planora.version2.services.interfaces.FrameComponentService;

public class PlanoraButtonBoxService implements FrameComponentService{

    // attributes
    private final FrameComponent buttonBox;

    private final FrameComponentService headerService;

    private final Button buttonClose;
    private final Button buttonMinimize;
    private final Button buttonMaximize;

    // constructor
    public PlanoraButtonBoxService(FrameComponentService nHeaderService){
        this.headerService = nHeaderService;
        this.buttonBox = new ButtonBox(this);

        this.buttonClose = new Button(Colors.APPLE_CLOSE);
        this.buttonMinimize = new Button(Colors.APPLE_MINIMIZE);
        this.buttonMaximize = new Button(Colors.APPLE_MAXIMIZE);
        this.buttonMinimize.prepareComponent();
        this.buttonMaximize.prepareComponent();
        this.buttonClose.prepareComponent();
        this.buttonBox.addComponent(this.buttonClose, null);
        this.buttonBox.addComponent(this.buttonMinimize, null);
        this.buttonBox.addComponent(this.buttonMaximize, null);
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
        this.refresh();
    }

    public void removeHoverEffect(){
        this.buttonBox.setSize(new Dimension(60, 0));
        this.buttonBox.activateBorder(0);
        this.headerService.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        this.refresh();
    }
    
}
