package de.timonexus.planora.version2.frame;

import java.awt.Component;
import java.awt.Point;

public interface Frame {

    default void prepareFrame(){
        skinFrame();
    }

    void skinFrame();

    boolean openFrame();
    boolean closeFrame();
    
    void addComponent(FrameComponent nFrameComponent, String nBorderLayoutPosition);
    void addBrowserComponent(Component nBrowserManager);

    boolean refresh();

    boolean isMaximized();
    Point getLocation();
    void setLocation(Point nPoint);

    void minimize();
    void maximize();
}
