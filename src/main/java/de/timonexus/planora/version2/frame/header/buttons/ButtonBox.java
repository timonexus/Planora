package de.timonexus.planora.version2.frame.header.buttons;

import java.awt.Dimension;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.BoxLayout;
import javax.swing.JComponent;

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
        this.setPreferredSize(new Dimension(50, 0));
        this.setRadius(20);
        this.setBackground(Colors.APP_BAR.getColor());
        this.setLayout(new BoxLayout(this, BoxLayout.X_AXIS));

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
        this.add((JComponent) nFrameComponent);
    }

    public void setSize(Dimension d) {
        super.setPreferredSize(d);
        refresh();
    }
    public void activateBorder(int nThickness) {
        this.setRoundedBorder(Colors.TEXT_DISABLED.getColor(), nThickness, BorderPlacement.OUTSIDE);
    }

    public void refresh() {
        this.revalidate();
        this.repaint();
    }

    
}
