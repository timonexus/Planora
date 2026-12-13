package de.timonexus.planora.frame.header;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Point;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.BorderFactory;
import javax.swing.JComponent;
import javax.swing.border.Border;

import de.timonexus.planora.frame.interfaces.UIComponent_TB;
import de.timonexus.planora.services.frame.header.PlanoraFrameHeaderService_TB;
import de.timonexus.planora.utils.RoundedPanel;
import de.timonexus.planora.utils.enums.Colors;

public class PlanoraFrameHeader_TB extends RoundedPanel implements UIComponent_TB{

    // attributes
    private Point dragPoint;
    private final PlanoraFrameHeaderService_TB headerService;

    // constructor
    public PlanoraFrameHeader_TB(PlanoraFrameHeaderService_TB nHeaderService_TB){
        this.headerService = nHeaderService_TB;
    }


    public void skinComponent() {
        this.setCornerRadii(10, 10, 0, 0);
        this.setBackground(Colors.BASE.getColor());
        this.setSideBorder(Colors.CARDS.getColor(), 1, Side.BOTTOM);
        this.setPreferredSize(new Dimension(0, 40));
        this.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        this.setLayout(new BorderLayout());

        addDragListener();
    }

    public void addComponent(JComponent nComponent, String nBorderPosition) {
        this.add(nComponent, nBorderPosition);
        refresh();
    }

    public void refresh() {
        this.revalidate();
        this.repaint();
    }

    private void addDragListener(){
        this.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e){
                dragPoint = e.getPoint();
            }

            @Override
            public void mouseReleased(MouseEvent e){
                dragPoint = null;
            }
        });

        this.addMouseMotionListener(new MouseAdapter() {
            @Override
            public void mouseDragged(MouseEvent e) {
                if(headerService.frameIsMaximized() || dragPoint == null){
                    return;
                }

                Point location = headerService.getFrameLocation();

                headerService.setFrameLocation(new Point(location.x + e.getX() - dragPoint.x, location.y + e.getY() - dragPoint.y));
            }
        });
    }

    public void setBorder(Border nBorder){
        super.setBorder(nBorder);
    }
    
}
