package de.timonexus.planora.services.frame;

import java.awt.BorderLayout;
import java.net.URL;

import javax.swing.JComponent;
import javax.swing.SwingUtilities;

import de.timonexus.planora.desktop.BrowserManager;
import de.timonexus.planora.desktop.FrontendInstaller;
import de.timonexus.planora.frame.PlanoraFrame_TB;
import de.timonexus.planora.services.abstractClasses.frame.FrameServiceAbstract;
import de.timonexus.planora.services.frame.header.PlanoraFrameHeaderService_TB;

public class PlanoraFrameService_TB extends FrameServiceAbstract{

    // attributes
    private final PlanoraFrameHeaderService_TB frameHeader;
    private final BrowserManager browserManager;

    private boolean initialized = false;

    // constructor
    public PlanoraFrameService_TB(){
        super(new PlanoraFrame_TB());

        this.frameHeader = new PlanoraFrameHeaderService_TB(this);
        this.browserManager = new BrowserManager();
    }

    @Override
    public void prepareFrame() {
        this.frame.prepareFrame();
        this.prepareComponent();
    }

    // initialization
    public void prepareComponent(){
        if(SwingUtilities.isEventDispatchThread()) throw new IllegalStateException("PlanoraFrameService_TB.prepareComponent() must not run on the EDT.");
        if(this.initialized) return;

        try {
            URL pageUrl = FrontendInstaller.install();
            this.browserManager.initialize(pageUrl);
            SwingUtilities.invokeAndWait(() -> {
                this.frame.prepareFrame();
                this.frame.addComponent(this.frameHeader.getJComponent(), BorderLayout.NORTH);
                this.frame.addComponent((JComponent) this.browserManager.getBrowserComponent(), BorderLayout.CENTER);
            });
            this.initialized = true;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            this.browserManager.close();
            throw new IllegalStateException("Planora initialization was interrupted.", e);
        } catch (Exception e) {
            this.browserManager.close();
            throw new IllegalStateException("Failed to initialize Planora.", e);
        }
    }

    @Override
    public void openFrame() {
        this.frame.openFrame();
    }

    @Override
    public void closeFrame() {
        this.browserManager.close();
        this.frame.closeFrame();
    }
    
}
