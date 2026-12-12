package de.timonexus.planora.services.frame.header.buttons;

import java.awt.Dimension;

import javax.swing.BorderFactory;
import javax.swing.JComponent;

import de.timonexus.planora.frame.header.buttons.PlanoraFrameHeaderBB_TB;
import de.timonexus.planora.services.frame.header.PlanoraFrameHeaderService_TB;
import de.timonexus.planora.services.frame.header.buttons.buttons.PlanoraFrameHeaderBCloseService_TB;
import de.timonexus.planora.services.frame.header.buttons.buttons.PlanoraFrameHeaderBMaximizeService_TB;
import de.timonexus.planora.services.frame.header.buttons.buttons.PlanoraFrameHeaderBMinimizeService_TB;
import de.timonexus.planora.services.interfaces.Service_TB;
import de.timonexus.planora.services.interfaces.frame.FrameService_TB;
import de.timonexus.planora.services.interfaces.frame.UIComponentService_TB;

public class PlanoraFrameHeaderBBService_TB implements Service_TB, UIComponentService_TB{

    // attributes
    private final PlanoraFrameHeaderBB_TB buttonBox;
    private final PlanoraFrameHeaderService_TB headerService;

    private final PlanoraFrameHeaderBCloseService_TB closeButton;
    private final PlanoraFrameHeaderBMinimizeService_TB minimizieButton;
    private final PlanoraFrameHeaderBMaximizeService_TB maximizeButton;

    // constructor
    public PlanoraFrameHeaderBBService_TB(PlanoraFrameHeaderService_TB nHeaderService, FrameService_TB nFrameService){
        this.buttonBox = new PlanoraFrameHeaderBB_TB(this);
        this.headerService = nHeaderService;

        this.closeButton = new PlanoraFrameHeaderBCloseService_TB(nFrameService, this);
        this.minimizieButton = new PlanoraFrameHeaderBMinimizeService_TB(nFrameService, this);
        this.maximizeButton = new PlanoraFrameHeaderBMaximizeService_TB(nFrameService, this);
        this.buttonBox.add(closeButton.getJComponent());
        this.buttonBox.add(minimizieButton.getJComponent());
        this.buttonBox.add(maximizeButton.getJComponent());
    }

    public void refresh() {
        this.closeButton.refresh();
        this.minimizieButton.refresh();
        this.maximizeButton.refresh();

        this.buttonBox.refresh();
    }

    public JComponent getJComponent() {
        this.buttonBox.skinComponent();
        return (JComponent) this.buttonBox;
    }

    public void executeHoverAction() {
        this.buttonBox.setSize(new Dimension(80, 0));
        this.buttonBox.activateBorder(1);
        this.headerService.setBorder(BorderFactory.createEmptyBorder(5, 20, 5, 20));
        this.closeButton.setState(2);
        this.minimizieButton.setState(2);
        this.maximizeButton.setState(2);
        this.refresh();
    }

    public void removeHoverEffect(){
        this.buttonBox.setSize(new Dimension(60, 0));
        this.buttonBox.activateBorder(0);
        this.headerService.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        this.closeButton.setState(1);
        this.minimizieButton.setState(1);
        this.maximizeButton.setState(1);
        this.refresh();
    }

}