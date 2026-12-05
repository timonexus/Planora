package de.timonexus.planora.version2.services.abstract_classes;

import de.timonexus.planora.version2.frame.FrameComponent;
import de.timonexus.planora.version2.frame.header.buttons.Button;
import de.timonexus.planora.version2.services.frame.header.PlanoraFrameHeaderService;
import de.timonexus.planora.version2.services.interfaces.ButtonService;
import de.timonexus.planora.version2.services.interfaces.FrameService;

public abstract class ButtonServiceAbstract implements ButtonService{

    // attributes
    protected final Button button;

    protected final FrameService frameService;

    // constructor
    public ButtonServiceAbstract(Button nButton, FrameService nFrameService){
        this.button = nButton;
        this.frameService = nFrameService;
    }

    public void refresh() {
        this.button.refresh();
    }
    public FrameComponent getFrameComponent() {
        this.button.prepareComponent();
        return this.button;
    }
    public void setRadius(int nRadius) {
        this.button.setRadius(nRadius);
    }

    @Override
    public void executeHoverAction() {
        ((PlanoraFrameHeaderService) this.frameService.getHeaderService()).getButtonBoxService().executeHoverAction();
    }

    @Override
    public void removeHoverEffect() {
        ((PlanoraFrameHeaderService) this.frameService.getHeaderService()).getButtonBoxService().removeHoverEffect();
    }

}
