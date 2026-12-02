package de.timonexus.planora.version2.frame;

public interface FrameComponent {
    
    default void prepareComponent(){
        skinComponent();
    }

    void skinComponent();

    void addComponent(FrameComponent nFrameComponent, String nBorderLayoutPosition);
}
