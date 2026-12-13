package de.timonexus.planora.frame.interfaces;

import javax.swing.JComponent;
import java.awt.Point;

public interface Frame_TB {

    default void prepareFrame(){
        skinFrame();
    }

    void skinFrame();
    
    void addComponent(JComponent nComponent, String nBorderPosition);

    void openFrame();
    void closeFrame();

    void refresh();

    boolean isMaximized();
    Point getLocation();
    void setLocation(Point nPoint);

    void maximize();
    void minimize();
}
