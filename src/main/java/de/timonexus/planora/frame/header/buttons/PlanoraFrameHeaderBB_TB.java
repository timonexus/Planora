package de.timonexus.planora.frame.header.buttons;

import java.awt.Component;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.JComponent;

import de.timonexus.planora.frame.interfaces.UIComponent_TB;
import de.timonexus.planora.services.frame.header.buttons.PlanoraFrameHeaderBBService_TB;
import de.timonexus.planora.utils.RoundedPanel;
import de.timonexus.planora.utils.enums.Colors;

public class PlanoraFrameHeaderBB_TB extends RoundedPanel implements UIComponent_TB{

    // attributes
    private final PlanoraFrameHeaderBBService_TB buttonBoxService;

    // constructor
    public PlanoraFrameHeaderBB_TB(PlanoraFrameHeaderBBService_TB nButtonBoxService){
        this.buttonBoxService = nButtonBoxService;
    }

    @Override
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

    @Override
    public void addComponent(JComponent nComponent, String nBorderPosition) {
        nComponent.setAlignmentY(Component.CENTER_ALIGNMENT);
        super.add(nComponent);
    }

    @Override
    public void refresh() {
        this.revalidate();
        this.repaint();
    }

    public void setSize(Dimension nD){
        super.setPreferredSize(nD);
        refresh();
    }
    public void activateBorder(int nThickness){
        this.setRoundedBorder(Colors.TEXT_DISABLED.getColor(), nThickness, BorderPlacement.OUTSIDE);
    }
    
}
