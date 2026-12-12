package de.timonexus.planora.services.frame.header.buttons;

import java.awt.Dimension;

import javax.swing.BorderFactory;
import javax.swing.JComponent;

import de.timonexus.planora.frame.header.buttons.PlanoraFrameHeaderBB_TB;
import de.timonexus.planora.services.frame.header.PlanoraFrameHeaderService_TB;
import de.timonexus.planora.services.interfaces.Service_TB;
import de.timonexus.planora.services.interfaces.frame.UIComponentService_TB;

public class PlanoraFrameHeaderBBService_TB implements Service_TB, UIComponentService_TB{

    // attributes
    private final PlanoraFrameHeaderBB_TB buttonBox;
    private final PlanoraFrameHeaderService_TB headerService;

    // constructor
    public PlanoraFrameHeaderBBService_TB(PlanoraFrameHeaderService_TB nHeaderService){
        this.buttonBox = new PlanoraFrameHeaderBB_TB(this);
        this.headerService = nHeaderService;
    }

    public void refresh() {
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
        //this.buttonClose.setRadius(16);
        //this.buttonMaximize.setRadius(16);
        //this.buttonMinimize.setRadius(16);
        this.refresh();
    }

    public void removeHoverEffect(){
        this.buttonBox.setSize(new Dimension(60, 0));
        this.buttonBox.activateBorder(0);
        this.headerService.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        //this.buttonClose.setRadius(10);
        //this.buttonMinimize.setRadius(10);
        //this.buttonMaximize.setRadius(10);
        this.refresh();
    }

}