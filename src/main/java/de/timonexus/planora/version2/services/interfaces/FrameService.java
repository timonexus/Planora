package de.timonexus.planora.version2.services.interfaces;

import de.timonexus.planora.version2.frame.Frame;

public interface FrameService {

    boolean openFrame();
    boolean closeFrame();
    boolean minimizeFrame();
    boolean maximizeFrame();
    Frame getFrame();
    
    
}
