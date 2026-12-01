package de.timonexus.planora.version2.frame.header;

import java.awt.Dimension;

import de.timonexus.planora.utils.RoundedPanel;
import de.timonexus.planora.utils.enums.Colors;
import de.timonexus.planora.version2.frame.FrameComponent;

public class FrameHeader extends RoundedPanel implements FrameComponent{
    
    public void skinComponent(){
        this.setCornerRadii(10, 10, 0, 0);
        this.setBackground(Colors.BASE.getColor());
        this.setPreferredSize(new Dimension(0, 50));
    }
}
