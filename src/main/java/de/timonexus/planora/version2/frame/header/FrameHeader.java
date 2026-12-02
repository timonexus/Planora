package de.timonexus.planora.version2.frame.header;

import java.awt.Dimension;
import java.awt.Point;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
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
        this.setPreferredSize(new Dimension(0, 40));

        addDragListener();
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
