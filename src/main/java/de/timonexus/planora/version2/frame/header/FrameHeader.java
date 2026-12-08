package de.timonexus.planora.version2.frame.header;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Point;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.BorderFactory;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.border.Border;

import de.timonexus.planora.utils.RoundedPanel;
import de.timonexus.planora.utils.enums.Colors;
import de.timonexus.planora.version2.frame.FrameComponent;
import de.timonexus.planora.version2.services.interfaces.FrameComponentService;

public class FrameHeader extends RoundedPanel implements FrameComponent{

    // attributes
    private Point dragPoint;
    private FrameComponentService serviceHeader;

    // constructor
    public FrameHeader(FrameComponentService nServiceHeader){
        this.serviceHeader = nServiceHeader;
    }
    
    public void skinComponent(){
        this.setCornerRadii(10, 10, 0, 0);
        this.setBackground(Colors.BASE.getColor());
        this.setSideBorder(Colors.CARDS.getColor(), 1, Side.BOTTOM);
        this.setPreferredSize(new Dimension(0, 40));
        this.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        this.setLayout(new BorderLayout());

        addDragListener();
    }

    public void addComponent(FrameComponent nFrameComponent, String nBorderLayoutPosition) {
        this.add((JComponent) nFrameComponent, nBorderLayoutPosition);
    }
    public void addLabels(JLabel nLabel) {
    }

    public void setSize(Dimension d) {
        super.setSize(d);
    }

    public void setBorder(Border border) {
        super.setBorder(border);
    }

    public void activateBorder(int nThickness) {
        this.setRoundedBorder(Colors.TEXT_DISABLED.getColor(), nThickness, BorderPlacement.OUTSIDE);
    }

    public void refresh() {
        this.revalidate();
        this.repaint();
    }


    private void addDragListener() {
        this.addMouseListener(new MouseAdapter() {

            @Override
            public void mousePressed(MouseEvent e) {
                dragPoint = e.getPoint();
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                dragPoint = null;
            }
        });

        this.addMouseMotionListener(new MouseAdapter() {

            @Override
            public void mouseDragged(MouseEvent e) {
                if (serviceHeader.frameIsMaximized() || dragPoint == null) {
                    return;
                }

                Point location = serviceHeader.getFrameLocation();

                serviceHeader.setFrameLocation(new Point(
                    location.x + e.getX() - dragPoint.x,
                    location.y + e.getY() - dragPoint.y
                ));
            }
        });
    }
}
