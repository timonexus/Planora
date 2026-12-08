package de.timonexus.planora.version2.services.interfaces;

import java.awt.Point;


import de.timonexus.planora.version2.frame.Frame;
import de.timonexus.planora.version2.frame.FrameComponent;

public interface FrameService {

    boolean openFrame();
    boolean closeFrame();
    boolean minimizeFrame();
    boolean maximizeFrame();
    Frame getFrame();

    void addComponent(FrameComponent nFrameComponent, String nBorderLayoutPosition);

    void prepareFrame();

    boolean isMaximized();
    Point getLocation();
    void setLocation(Point nPoint);

    FrameComponentService getHeaderService();
}
