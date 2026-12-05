package de.timonexus.planora.version2.frame.header.buttons;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.GridBagLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;

import de.timonexus.planora.utils.RoundedPanel;
import de.timonexus.planora.utils.enums.Colors;
import de.timonexus.planora.version2.frame.FrameComponent;
import de.timonexus.planora.version2.services.interfaces.ButtonService;

public class Button extends JPanel implements FrameComponent{

    // attriubtes
    private final Color backgroundColor;

    private final RoundedPanel circlePanel;
    private ButtonService buttonService;

    // constructor
    public Button(Colors nBackgroundColor){
        this.backgroundColor = nBackgroundColor.getColor();

        this.circlePanel = new RoundedPanel();
    }

    public void skinComponent() {
        this.setOpaque(false);
        this.setLayout(new GridBagLayout());

        skinCirclePanel();
    }

    private void skinCirclePanel(){
        this.circlePanel.setPreferredSize(new Dimension(10, 10));
        this.circlePanel.setMaximumSize(new Dimension(10, 10));
        this.circlePanel.setRadius(200);
        this.circlePanel.setBackground(this.backgroundColor);
        this.circlePanel.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        this.circlePanel.setLayout(new BorderLayout());

        this.circlePanel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                buttonService.execute();
            }

            @Override
            public void mouseEntered(MouseEvent e) {
                buttonService.executeHoverAction();
            }
            @Override
            public void mouseExited(MouseEvent e) {
                buttonService.removeHoverEffect();
            }
        });

        this.add(circlePanel);
    }

    public void addComponent(FrameComponent nFrameComponent, String nBorderLayoutPosition) {
        this.circlePanel.add((JComponent) nFrameComponent, nBorderLayoutPosition);
    }

    public void addLabels(JLabel nLabel) {
        this.circlePanel.add(nLabel, BorderLayout.CENTER);
    }

    public void activateBorder(int nThickness) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'activateBorder'");
    }

    public void setRadius(int nRadius){
        this.circlePanel.setMaximumSize(new Dimension(nRadius, nRadius));
        this.circlePanel.setPreferredSize(new Dimension(nRadius, nRadius));
        this.refresh();
    }

    public void refresh() {
        this.revalidate();
        this.repaint();
    }

    public void setButtonService(ButtonService buttonService) {
        this.buttonService = buttonService;
    }

    public Dimension getSize() {
        return this.circlePanel.getMaximumSize();
    }
    public void removeAll() {
        this.circlePanel.removeAll();
    }
            
}
