package de.timonexus.planora.version2.frame;

import java.awt.Dimension;

import javax.swing.JLabel;
import javax.swing.border.Border;

public interface FrameComponent {
    
    default void prepareComponent(){
        skinComponent();
    }

    void skinComponent();

    void addComponent(FrameComponent nFrameComponent, String nBorderLayoutPosition);
    void addLabels(JLabel nLabel);

    void setSize(Dimension nDimension);
    Dimension getSize();
    void activateBorder(int nThickness);
    void setBorder(Border nBorder);

    void refresh();
    void removeAll();
}
