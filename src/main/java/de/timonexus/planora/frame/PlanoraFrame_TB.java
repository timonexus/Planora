package de.timonexus.planora.frame;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Point;

import javax.swing.JComponent;
import javax.swing.JFrame;

import de.timonexus.planora.frame.interfaces.Frame_TB;

public class PlanoraFrame_TB extends JFrame implements Frame_TB{

    public void skinFrame() {
        this.setTitle("Planora");
        this.setSize(new Dimension(1500 , 800));
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        //this.setIconImage(Logo.DEFAULT_LOGO.getImageForTaskbar());

        this.setUndecorated(true);
        this.setBackground(new Color(0, 0, 0, 0));

        this.setLayout(new BorderLayout());
    }

    public void addComponent(JComponent nComponent, String nBorderPosition) {
        super.add(nComponent, nBorderPosition);
    }

    public void openFrame() {
        this.setVisible(true);
    }

    public void closeFrame() {
        this.dispose();
    }

    public void refresh() {
        this.revalidate();
        this.repaint();
    }

    public boolean isMaximized() {
        return this.getExtendedState() == JFrame.MAXIMIZED_BOTH;
    }

    public Point getLocation() {
        return super.getLocation();
    }

    public void setLocation(Point nPoint) {
        super.setLocation(nPoint);
    }

    public void maximize() {
        if(this.getExtendedState() == JFrame.NORMAL){
            this.setExtendedState(JFrame.MAXIMIZED_BOTH);
        }else{
            this.setExtendedState(JFrame.NORMAL);
        }
    }

    public void minimize() {
        this.setState(JFrame.ICONIFIED);
    }
    
}
