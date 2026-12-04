package de.timonexus.planora.version2.frame.header.buttons;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;

import javax.swing.JPanel;

import de.timonexus.planora.utils.RoundedPanel;
import de.timonexus.planora.utils.enums.Colors;
import de.timonexus.planora.version2.frame.FrameComponent;

public class Button extends JPanel implements FrameComponent{

    // attriubtes
    private final Color backgroundColor;

    private final RoundedPanel circlePanel;

    // constructor
    public Button(Colors nBackgroundColor){
        this.backgroundColor = nBackgroundColor.getColor();

        this.circlePanel = new RoundedPanel();
    }

    @Override
    public void skinComponent() {
        this.setOpaque(false);
        this.setLayout(new FlowLayout(FlowLayout.CENTER));

        skinCirclePanel();
    }

    private void skinCirclePanel(){
        this.circlePanel.setPreferredSize(new Dimension(10, 10));
        this.circlePanel.setMaximumSize(new Dimension(10, 10));
        this.circlePanel.setRadius(200);
        this.circlePanel.setBackground(this.backgroundColor);
        this.circlePanel.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        this.add(circlePanel);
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
        this.revalidate();
        this.doLayout();
        this.repaint();
    }
    
}
