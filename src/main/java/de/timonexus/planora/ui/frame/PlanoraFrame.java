package de.timonexus.planora.ui.frame;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Point;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.awt.geom.RoundRectangle2D;

import javax.swing.*;

import de.timonexus.planora.ui.Component;
import de.timonexus.planora.ui.formulars.LayeredPane;
import de.timonexus.planora.ui.pages.DefaultPage;
import de.timonexus.planora.utils.enums.Colors;
import de.timonexus.planora.utils.enums.Logo;

public class PlanoraFrame extends JFrame implements Frame{

    // attributes

    // constructor
    public PlanoraFrame(){
    }

    @Override
    public void skinFrame() {
        this.setTitle("Planora");
        this.setSize(new Dimension(1500 , 800));
        this.setLocationRelativeTo(null);
        this.getContentPane().setBackground(Colors.BASE.getColor());
        this.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        this.addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent e) {
                closeHandler.run();
            }
        });
        this.setIconImage(Logo.DEFAULT_LOGO.getImageForTaskbar());

        this.setUndecorated(true);
        this.setBackground(new Color(0, 0, 0, 0));

        this.addComponentListener(new ComponentAdapter() {
            @Override
            public void componentResized(ComponentEvent e) {
                updateWindowShape();
            }
        });
        this.updateWindowShape();

        this.setLayout(new BorderLayout());
    }

    @Override
    public void prepareComponents() {
    }

    @Override
    public void addComponents() {
    }

    @Override
    public void setPage(DefaultPage nDefaultPage) {
    }

    @Override
    public void refresh() {
        this.revalidate();
        this.repaint();
    }

    @Override
    public LayeredPane getLayeredPage() {
        return null;
    }

    @Override
    public void setVisible(boolean isVisible) {
        super.setVisible(isVisible);
    }
    @Override
    public void maximize() {
        if(this.getExtendedState() == JFrame.NORMAL){
            this.setExtendedState(JFrame.MAXIMIZED_BOTH);
        }else{
            this.setExtendedState(JFrame.NORMAL);
        }
    }
    @Override
    public void minimize() {
        this.setState(JFrame.ICONIFIED);
    }
    @Override
    public void close() {
        this.dispose();
    }

    @Override
    public void add(Component nComponent, String nBorderLayout) {
        super.add((JComponent) nComponent, nBorderLayout);
    }
    @Override
    public void addBrowserComponent(java.awt.Component nComponent) {
        super.add(nComponent, BorderLayout.CENTER);
    }

    @Override
    public boolean isMaximized() {
        return this.getExtendedState() == JFrame.MAXIMIZED_BOTH;
    }

    @Override
    public Point getLocation() {
        return super.getLocation();
    }

    @Override
    public void setLocation(Point nPoint) {
        super.setLocation(nPoint);
    }


    private void updateWindowShape(){
        int width = this.getWidth();
        int height = this.getHeight();

        if(width > 0 && height > 0){
            this.setShape(new RoundRectangle2D.Double(0, 0, width, height, 24, 24));
        }
    }
    
    private Runnable closeHandler = () -> {};

    @Override
    public void setCloseHandler(Runnable nCloseHandler) {
        this.closeHandler = nCloseHandler;
    }
}
