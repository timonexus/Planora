package de.timonexus.planora.version2.frame.header.buttons;

import java.awt.Dimension;

import javax.swing.JComponent;

import de.timonexus.planora.utils.RoundedPanel;
import de.timonexus.planora.utils.enums.Colors;
import de.timonexus.planora.version2.frame.FrameComponent;

public class ButtonBox extends RoundedPanel implements FrameComponent{

    public void skinComponent() {
        this.setPreferredSize(new Dimension(100, 0));
        this.setRadius(5);
        this.setBackground(Colors.APP_BAR.getColor());
    }

    public void addComponent(FrameComponent nFrameComponent, String nBorderLayoutPosition) {
        this.add((JComponent) nFrameComponent, nBorderLayoutPosition);
    }
    
}
