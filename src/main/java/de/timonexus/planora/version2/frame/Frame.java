package de.timonexus.planora.version2.frame;

import java.awt.Point;

public interface Frame {

    default void prepareFrame(){
        skinFrame();
    }

    void skinFrame();

    boolean openFrame();
    boolean closeFrame();
    
    void addComponent(FrameComponent nFrameComponent, String nBorderLayoutPosition);

    boolean refresh();

    boolean isMaximized();
    Point getLocation();
    void setLocation(Point nPoint);

    void minimize();
    void maximize();
}
