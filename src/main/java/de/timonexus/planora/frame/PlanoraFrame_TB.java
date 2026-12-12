package de.timonexus.planora.frame;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Point;

import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.border.EmptyBorder;

import de.timonexus.planora.frame.interfaces.Frame_TB;
import de.timonexus.planora.utils.RoundedPanel;
import de.timonexus.planora.utils.RoundedPanel.BorderPlacement;
import de.timonexus.planora.utils.enums.Colors;
import de.timonexus.planora.utils.enums.Logo;

public class PlanoraFrame_TB extends JFrame implements Frame_TB{

    // attributes
    private final RoundedPanel basePanel;

    // constuctor
    public PlanoraFrame_TB(){
        this.basePanel = new RoundedPanel();
    }

    public void skinFrame() {
        this.setTitle("Planora");
        this.setSize(new Dimension(1500 , 800));
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        this.setIconImage(Logo.DEFAULT_LOGO.getImageForTaskbar());

        this.setUndecorated(true);
        this.setBackground(new Color(0, 0, 0, 0));

        this.setLayout(new BorderLayout());

        skinBasePanel();
    }

    public void skinBasePanel(){
        this.basePanel.setBackground(Colors.BASE.getColor());
        this.basePanel.setRoundedBorder(Colors.TEXT_DISABLED.getColor(), 1, BorderPlacement.OUTSIDE);
        this.basePanel.setBorder(new EmptyBorder(1, 1, 1, 1));
        this.basePanel.setRadius(10);
        this.basePanel.setLayout(new BorderLayout());
        super.add(this.basePanel, BorderLayout.CENTER);
    }

    public void addComponent(JComponent nComponent, String nBorderPosition) {
        this.basePanel.add(nComponent, nBorderPosition);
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
