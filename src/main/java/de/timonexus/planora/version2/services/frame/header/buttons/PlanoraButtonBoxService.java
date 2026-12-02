package de.timonexus.planora.version2.services.frame.header.buttons;

import java.awt.Point;

import de.timonexus.planora.version2.frame.FrameComponent;
import de.timonexus.planora.version2.frame.header.buttons.ButtonBox;
import de.timonexus.planora.version2.services.interfaces.FrameComponentService;

public class PlanoraButtonBoxService implements FrameComponentService{

    // attributes
    private final FrameComponent buttonBox;

    // constructor
    public PlanoraButtonBoxService(){
        this.buttonBox = new ButtonBox();
    }

    public boolean refresh() {
        throw new UnsupportedOperationException("Unimplemented method 'refresh'");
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
    
}
