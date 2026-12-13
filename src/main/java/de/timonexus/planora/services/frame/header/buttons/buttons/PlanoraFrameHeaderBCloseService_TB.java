package de.timonexus.planora.services.frame.header.buttons.buttons;

import de.timonexus.planora.frame.header.buttons.PlanoraFrameHeaderB_TB;
import de.timonexus.planora.services.abstractClasses.frame.PlanoraFrameHeaderBServiceAbstract;
import de.timonexus.planora.services.frame.header.buttons.PlanoraFrameHeaderBBService_TB;
import de.timonexus.planora.services.interfaces.frame.FrameService_TB;
import de.timonexus.planora.utils.enums.Colors;
import de.timonexus.planora.utils.enums.Icons;

public class PlanoraFrameHeaderBCloseService_TB extends PlanoraFrameHeaderBServiceAbstract{

    public PlanoraFrameHeaderBCloseService_TB(FrameService_TB nFrameService, PlanoraFrameHeaderBBService_TB nButtonBoxService) {
        super(new PlanoraFrameHeaderB_TB(Colors.APPLE_CLOSE), nFrameService, nButtonBoxService, Icons.WINDOW_CLOSE_DARK.getIconLabel());
        this.button.setButtonService(this);
    }

    public void execute(){
        this.frameService.closeFrame();
    }
    
}
