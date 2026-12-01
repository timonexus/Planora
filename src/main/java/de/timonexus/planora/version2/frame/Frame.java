package de.timonexus.planora.version2.frame;

public interface Frame {

    default void prepareFrame(){
        skinFrame();
    }

    void skinFrame();

    boolean openFrame();
    boolean closeFrame();
    
    void addComponent(FrameComponent nFrameComponent, String nBorderLayoutPosition);
}
