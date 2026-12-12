package de.timonexus.planora.frame.interfaces;

import javax.swing.JComponent;

public interface UIComponent_TB {
    
    void skinComponent();

    void addComponent(JComponent nComponent, String nBorderPosition);

    void refresh();
}
