package de.timonexus.planora.service.frame;

import java.awt.BorderLayout;
import java.awt.Point;

import java.net.URL;

import javax.swing.SwingUtilities;

import de.timonexus.planora.desktop.BrowserManager;
import de.timonexus.planora.service.frame.header.PlanoraFrameHeaderService;
import de.timonexus.planora.service.services.ComponentService;
import de.timonexus.planora.service.services.FrameService;
import de.timonexus.planora.ui.Component;
import de.timonexus.planora.ui.frame.Frame;
import de.timonexus.planora.ui.frame.PlanoraFrame;

public class PlanoraFrameService implements FrameService{

    // attributes
    private final Frame frame;

    private final ComponentService header;

    private final BrowserManager browserManager;

    // constructor
    public PlanoraFrameService() {
        this(new PlanoraFrame(), null, new BrowserManager());
    }

    public PlanoraFrameService(Frame nFrame, ComponentService nHeader) {
        this(nFrame, nHeader, new BrowserManager());
    }

    public PlanoraFrameService(
        Frame nFrame,
        ComponentService nHeader,
        BrowserManager nBrowserManager
    ) {
        this.frame = nFrame;
        this.header = nHeader != null
                ? nHeader
                : new PlanoraFrameHeaderService(this);
        this.browserManager = nBrowserManager;

        this.frame.setCloseHandler(this::close);
    }

    @Override
    public void prepareComponent() {
        if (SwingUtilities.isEventDispatchThread()) {
            throw new IllegalStateException(
                "PlanoraFrameService.prepareComponent() must not run on the EDT."
            );
        }

        try {
            URL pageUrl = PlanoraFrameService.class
                    .getResource("/frontend/index.html");

            if (pageUrl == null) {
                throw new IllegalStateException(
                    "Frontend resource not found: /frontend/index.html"
                );
            }

            // Initialize Chromium outside the Swing EDT.
            this.browserManager.initialize(pageUrl);

            // Create and update Swing components on the EDT.
            SwingUtilities.invokeAndWait(() -> {
                this.frame.prepareFrame();

                this.header.prepareComponent();
                this.frame.add(
                    this.header.getComponent(),
                    BorderLayout.NORTH
                );

                this.frame.addBrowserComponent(
                    this.browserManager.getBrowserComponent()
                );
            });

        } catch (Exception e) {
            this.browserManager.close();

            throw new IllegalStateException(
                "Failed to initialize Planora.",
                e
            );
        }
    }

    @Override 
    public void isVisible(boolean isVisible){
        this.frame.setVisible(isVisible);
    }

    @Override
    public void close() {
        try {
            this.browserManager.close();
        } finally {
            this.frame.close();
        }
    }

    @Override
    public void maximize() {
        this.frame.maximize();
    }

    @Override
    public void minimize() {
        this.frame.minimize();
    }


    @Override
    public void add(Component nComponent, String nBorderLayout) {
        this.frame.add(nComponent, nBorderLayout);
    }

    @Override
    public boolean isMaximized() {
        return this.frame.isMaximized();
    }
    @Override
    public void setLocation(Point nPoint) {
        this.frame.setLocation(nPoint);
    }
    @Override
    public Point getLocation() {
        return this.frame.getLocation();
    }
}
