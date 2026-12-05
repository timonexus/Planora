package de.timonexus.planora.version2.services.interfaces;

import de.timonexus.planora.version2.frame.FrameComponent;

public interface ButtonService {
    
    void refresh();
    void execute();
    void setRadius(int nRadius);

    FrameComponent getFrameComponent();

    void executeHoverAction();
    void removeHoverEffect();
}
