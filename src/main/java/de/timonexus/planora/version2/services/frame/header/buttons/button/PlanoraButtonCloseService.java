package de.timonexus.planora.version2.services.frame.header.buttons.button;

import de.timonexus.planora.utils.enums.Colors;
import de.timonexus.planora.utils.enums.Icons;
import de.timonexus.planora.version2.frame.header.buttons.Button;
import de.timonexus.planora.version2.services.abstract_classes.ButtonServiceAbstract;
import de.timonexus.planora.version2.services.interfaces.FrameService;

public class PlanoraButtonCloseService extends ButtonServiceAbstract{

    // constructor
    public PlanoraButtonCloseService(FrameService nFrameService){
        super(new Button(Colors.APPLE_CLOSE), nFrameService, Icons.WINDOW_CLOSE_DARK.getIconLabel());
        this.button.setButtonService(this);
    }

    public void execute() {
        this.frameService.closeFrame();
    }
    
}
