package de.timonexus.planora.version2.services.interfaces;

import java.awt.Point;

import javax.swing.border.Border;

import de.timonexus.planora.version2.frame.FrameComponent;

public interface FrameComponentService {

    boolean refresh();

    FrameComponent getFrameComponent();

    boolean frameIsMaximized();
    Point getFrameLocation();
    void setFrameLocation(Point nPoint);
    void setBorder(Border nBorder);

    void executeHoverAction();
    void removeHoverEffect();
}
