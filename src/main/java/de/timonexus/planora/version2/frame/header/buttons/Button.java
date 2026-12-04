package de.timonexus.planora.version2.frame.header.buttons;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;

import de.timonexus.planora.utils.RoundedPanel;
import de.timonexus.planora.utils.enums.Colors;
import de.timonexus.planora.version2.frame.FrameComponent;

public class Button extends RoundedPanel implements FrameComponent{

    // attriubtes
    private final Color backgroundColor;

    // constructor
    public Button(Colors nBackgroundColor){
        this.backgroundColor = nBackgroundColor.getColor();
    }

    @Override
    public void skinComponent() {
        this.setPreferredSize(new Dimension(10, 10));
        this.setMaximumSize(new Dimension(10, 10));
        this.setRadius(200);
        this.setBackground(this.backgroundColor);
        this.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    }

    @Override
    public void addComponent(FrameComponent nFrameComponent, String nBorderLayoutPosition) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'addComponent'");
    }

    @Override
    public void activateBorder(int nThickness) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'activateBorder'");
    }

    @Override
    public void refresh() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'refresh'");
    }
    
}
