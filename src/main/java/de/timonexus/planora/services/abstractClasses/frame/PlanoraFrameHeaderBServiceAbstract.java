package de.timonexus.planora.services.abstractClasses.frame;

import java.awt.BorderLayout;

import javax.swing.JComponent;
import javax.swing.JLabel;

import de.timonexus.planora.frame.header.buttons.PlanoraFrameHeaderB_TB;
import de.timonexus.planora.services.frame.header.buttons.PlanoraFrameHeaderBBService_TB;
import de.timonexus.planora.services.interfaces.frame.FrameService_TB;
import de.timonexus.planora.services.interfaces.frame.PlanoraFrameHeaderBService_TB;

public abstract class PlanoraFrameHeaderBServiceAbstract implements PlanoraFrameHeaderBService_TB{
    
    // attributes
    protected final PlanoraFrameHeaderB_TB button;
    protected final FrameService_TB frameService;
    protected final PlanoraFrameHeaderBBService_TB buttonBoxService;
    protected final JLabel iconLabel;

    // constructor
    public PlanoraFrameHeaderBServiceAbstract(PlanoraFrameHeaderB_TB nButton, FrameService_TB nFrameService, PlanoraFrameHeaderBBService_TB nButtonBoxService, JLabel nIconLabel){
        this.button = nButton;
        this.frameService = nFrameService;
        this.buttonBoxService = nButtonBoxService;
        this.iconLabel = nIconLabel;

    }

    public void refresh(){
        this.button.removeAll();
        this.button.addComponent(this.iconLabel, BorderLayout.CENTER);
        this.button.refresh();
    }

    public JComponent getJComponent() {
        this.button.skinComponent();
        return this.button;
    }

    public void setState(int nState){
        this.button.setState(nState);
    }

    public void executeHoverAction(){
        this.buttonBoxService.executeHoverAction();
    }
    public void removeHoverEffect(){
        this.buttonBoxService.removeHoverEffect();
    }
}
