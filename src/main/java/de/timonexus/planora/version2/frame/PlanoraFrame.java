package de.timonexus.planora.version2.frame;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Point;

import javax.swing.*;
import javax.swing.border.Border;

import de.timonexus.planora.utils.enums.Colors;
import de.timonexus.planora.utils.enums.Logo;

public class PlanoraFrame extends JFrame implements Frame{

    public void skinFrame() {
        this.setTitle("Planora");
        this.setSize(new Dimension(1500 , 800));
        this.setLocationRelativeTo(null);
        this.getContentPane().setBackground(Colors.BASE.getColor());
        this.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        this.setIconImage(Logo.DEFAULT_LOGO.getImageForTaskbar());

        this.setUndecorated(true);
        this.setBackground(new Color(0, 0, 0, 0));

        this.setLayout(new BorderLayout());
    }

    public boolean openFrame(){
        this.setVisible(true);

        return this.isVisible();
    }

    public boolean closeFrame(){
        this.dispose();
        return true;
    }


    public void addComponent(FrameComponent nFrameComponent, String nBorderLayoutPosition) {
        this.add((JComponent) nFrameComponent, nBorderLayoutPosition);
    }
    public void addBrowserComponent(Component nBrowserManager) {
        this.add(nBrowserManager, BorderLayout.CENTER);
    }

    public boolean refresh() {
        this.revalidate();
        this.repaint();

        return true;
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
    public void setBorder(Border nBorder) {
        this.setBorder(nBorder);
    };

    public void minimize() {
        this.setState(JFrame.ICONIFIED);
    }
    public void maximize() {
        if(this.getExtendedState() == JFrame.NORMAL){
            this.setExtendedState(JFrame.MAXIMIZED_BOTH);
        }else{
            this.setExtendedState(JFrame.NORMAL);
        }
    }
}
