package de.timonexus.planora.version2.frame.header.buttons;

import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.JComponent;
import javax.swing.JLabel;

import de.timonexus.planora.utils.RoundedPanel;
import de.timonexus.planora.utils.enums.Colors;
import de.timonexus.planora.version2.frame.FrameComponent;
import de.timonexus.planora.version2.services.frame.header.buttons.PlanoraButtonBoxService;

public class ButtonBox extends RoundedPanel implements FrameComponent{

    // attributes
    private final PlanoraButtonBoxService buttonBoxService;

    // constructor
    public ButtonBox(PlanoraButtonBoxService nButtonBoxService){
        this.buttonBoxService = nButtonBoxService;
    }

    public void skinComponent() {
        this.setPreferredSize(new Dimension(60, 0));
        this.setRadius(20);
        this.setBackground(Colors.APP_BAR.getColor());
        this.setLayout(new GridLayout(1, 0));

        this.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                buttonBoxService.executeHoverAction();
            }
            @Override
            public void mouseExited(MouseEvent e) {
                buttonBoxService.removeHoverEffect();
            }
        });
    }

    public void addComponent(FrameComponent nFrameComponent, String nBorderLayoutPosition) {
        JComponent component = (JComponent) nFrameComponent;

        component.setAlignmentY(java.awt.Component.CENTER_ALIGNMENT);

        this.add(component);
    }

    @Override
    public void addLabels(JLabel nLabel) {
    }

    public void setSize(Dimension d) {
        super.setPreferredSize(d);
        refresh();
    }
    public void activateBorder(int nThickness) {
        this.setRoundedBorder(Colors.TEXT_DISABLED.getColor(), nThickness, BorderPlacement.OUTSIDE);
    }

    @Override
    public void refresh() {
        this.revalidate();
        this.repaint();
    }

    
}
