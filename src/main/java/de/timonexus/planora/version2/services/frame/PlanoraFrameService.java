
package de.timonexus.planora.version2.services.frame;

import java.awt.BorderLayout;
import java.net.URL;

import javax.swing.SwingUtilities;

import de.timonexus.planora.version2.desktop.BrowserManager;
import de.timonexus.planora.version2.desktop.FrontendInstaller;
import de.timonexus.planora.version2.services.abstract_classes.FrameServiceAbstract;
import de.timonexus.planora.version2.services.frame.header.PlanoraFrameHeaderService;
import de.timonexus.planora.version2.services.interfaces.FrameComponentService;
import de.timonexus.planora.version2.frame.PlanoraFrame;

public class PlanoraFrameService extends FrameServiceAbstract {

    // Attributes
    private final FrameComponentService frameHeaderService;
    private final BrowserManager browserManager;

    private boolean initialized = false;

    // Constructor
    public PlanoraFrameService() {
        super(new PlanoraFrame());

        this.frameHeaderService = new PlanoraFrameHeaderService(this);
        this.browserManager = new BrowserManager();
    }

    public void prepareFrame() {
        this.frame.prepareFrame();
        this.prepareComponent();
    }

    // Initialization
    public void prepareComponent() {

        if (SwingUtilities.isEventDispatchThread()) {
            throw new IllegalStateException(
                "PlanoraFrameService.prepareComponent() must not run on the EDT."
            );
        }

        if (this.initialized) {
            return;
        }

        try {

            // 1. Install frontend
            System.out.println("[Planora] Installing frontend...");

            URL pageUrl = FrontendInstaller.install();

            // 2. Initialize Chromium
            System.out.println("[Planora] Initializing browser...");

            this.browserManager.initialize(
                pageUrl,
                status -> System.out.println("[Browser] " + status)
            );

            // 3. Prepare Swing components on the EDT
            SwingUtilities.invokeAndWait(() -> {

                System.out.println("[Planora] Preparing frame...");

                this.frame.prepareFrame();

                // 4. Prepare and add header
                System.out.println("[Planora] Preparing header...");

                this.addComponent(
                    this.frameHeaderService.getFrameComponent(),
                    BorderLayout.NORTH
                );

                // 5. Add browser component
                System.out.println("[Planora] Adding browser component...");

                this.frame.addBrowserComponent(this.browserManager.getBrowserComponent());

            });

            this.initialized = true;

            System.out.println("[Planora] Initialization completed.");

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();

            this.browserManager.close();

            throw new IllegalStateException(
                "Planora initialization was interrupted.",
                e
            );

        } catch (Exception e) {

            this.browserManager.close();

            throw new IllegalStateException(
                "Failed to initialize Planora.",
                e
            );
        }
    }

    // Header
    public FrameComponentService getHeaderService() {
        return this.frameHeaderService;
    }

    // Window controls
    public boolean minimizeFrame() {
        this.frame.minimize();
        return true;
    }

    public boolean maximizeFrame() {
        this.frame.maximize();
        return true;
    }

    // Open frame
    @Override
    public boolean openFrame() {

        if (!this.initialized) {
            throw new IllegalStateException(
                "Planora must be initialized before opening the frame."
            );
        }

        this.frame.openFrame();

        return true;
    }

    // Close frame
    @Override
    public boolean closeFrame() {

        try {
            this.browserManager.close();

        } finally {
            this.frame.closeFrame();
            this.initialized = false;
        }

        return true;
    }

}
