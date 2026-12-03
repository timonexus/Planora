package de.timonexus.planora.version2.frame;

import java.awt.Dimension;

import javax.swing.border.Border;

public interface FrameComponent {
    
    default void prepareComponent(){
        skinComponent();
    }

    void skinComponent();

    void addComponent(FrameComponent nFrameComponent, String nBorderLayoutPosition);

    void setSize(Dimension nDimension);
    void activateBorder(int nThickness);
    void setBorder(Border nBorder);

    void refresh();
}
