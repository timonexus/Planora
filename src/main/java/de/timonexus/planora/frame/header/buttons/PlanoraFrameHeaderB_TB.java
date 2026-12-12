package de.timonexus.planora.frame.header.buttons;

import java.awt.BorderLayout;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.GridBagLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.JComponent;
import javax.swing.JPanel;

import de.timonexus.planora.frame.interfaces.UIComponent_TB;
import de.timonexus.planora.services.interfaces.frame.PlanoraFrameHeaderBService_TB;
import de.timonexus.planora.utils.RoundedPanel;
import de.timonexus.planora.utils.enums.Colors;

public class PlanoraFrameHeaderB_TB extends JPanel implements UIComponent_TB{

    // attributes
    private final Colors backgroundColor;
    private final RoundedPanel circlePanel;

    private PlanoraFrameHeaderBService_TB buttonService;

    // constructor
    public PlanoraFrameHeaderB_TB(Colors nBackgroundColor){
        this.backgroundColor = nBackgroundColor;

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
        this.circlePanel.setBackground(this.backgroundColor.getColor());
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

        this.removeAll();
        this.add(circlePanel);
    }

    public void addComponent(JComponent nComponent, String nBorderPosition) {
        this.circlePanel.removeAll();
        if(this.circlePanel.getMaximumSize().getHeight() != 10){
            this.circlePanel.add(nComponent, nBorderPosition);
        }
    }

    public void refresh() {
        this.revalidate();
        this.repaint();
    }

    public void setState(int nState){
        switch (nState) {
            case 1:
                this.circlePanel.setMaximumSize(new Dimension(10, 10));
                this.circlePanel.setPreferredSize(new Dimension(10, 10));
                break;
            case 2:
                this.circlePanel.setMaximumSize(new Dimension(16, 16));
                this.circlePanel.setPreferredSize(new Dimension(16, 16));
                break;
            default:
                break;
        }
        this.refresh();
    }

    public void setButtonService(PlanoraFrameHeaderBService_TB nButtonService){
        this.buttonService = nButtonService;
    }
    
    public void removeAll(){
        this.circlePanel.removeAll();
    }
}
