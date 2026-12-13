package de.timonexus.planora.services.interfaces.frame;

import javax.swing.JComponent;

public interface PlanoraFrameHeaderBService_TB {
    
    void refresh();
    void execute();
    void setState(int nState);

    JComponent getJComponent();

    void executeHoverAction();
    void removeHoverEffect();
}
