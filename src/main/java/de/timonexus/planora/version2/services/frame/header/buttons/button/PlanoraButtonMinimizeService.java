package de.timonexus.planora.version2.services.frame.header.buttons.button;

import de.timonexus.planora.utils.enums.Colors;
import de.timonexus.planora.utils.enums.Icons;
import de.timonexus.planora.version2.frame.header.buttons.Button;
import de.timonexus.planora.version2.services.abstract_classes.ButtonServiceAbstract;
import de.timonexus.planora.version2.services.interfaces.FrameService;

public class PlanoraButtonMinimizeService extends ButtonServiceAbstract{

    // constructor
    public PlanoraButtonMinimizeService(FrameService nFrameService){
        super(new Button(Colors.APPLE_MINIMIZE), nFrameService, Icons.WINDOW_MINIMIZE_DARK.getIconLabel());
        this.button.setButtonService(this);
    }

    @Override
    public void execute() {
        this.frameService.minimizeFrame();
    }
    
}
