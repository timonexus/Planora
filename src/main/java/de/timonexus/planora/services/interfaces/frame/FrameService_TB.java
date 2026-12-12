package de.timonexus.planora.services.interfaces.frame;

import java.awt.Point;

import de.timonexus.planora.frame.interfaces.Frame_TB;

public interface FrameService_TB {

    void prepareFrame();
    
    void openFrame();
    void closeFrame();
    void minimizeFrame();
    void maximizeFrame();

    boolean isMaximized();
    Point getLocation();
    void setLocation(Point nPoint);

    Frame_TB getFrame();
}
