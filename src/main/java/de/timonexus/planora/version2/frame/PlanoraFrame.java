package de.timonexus.planora.version2.frame;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;

import javax.swing.*;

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
        this.prepareFrame();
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
    
}
