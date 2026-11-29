package de.timonexus.planora.desktop;

import java.awt.Component;
import java.io.File;
import java.net.URL;

import org.cef.CefApp;
import org.cef.CefClient;
import org.cef.browser.CefBrowser;
import org.cef.browser.CefMessageRouter;
import org.cef.handler.CefMessageRouterHandlerAdapter;

import de.timonexus.planora.desktop.bridge.JavaScriptBridge;
import me.friwi.jcefmaven.CefAppBuilder;

public class BrowserManager {

    // Attributes
    private CefApp cefApp;
    private CefClient cefClient;
    private CefBrowser cefBrowser;
    private JavaScriptBridge javaScriptBridge;

    // Constructor
    public BrowserManager() {
    }

    // Initialize browser
    public void initialize(URL pageUrl) throws Exception {

        if (this.cefApp != null) {
            throw new IllegalStateException(
                "Browser has already been initialized."
            );
        }

        CefAppBuilder builder = new CefAppBuilder();

        // Store native browser files outside the project directory
        builder.setInstallDir(
            new File(
                System.getProperty("user.home"),
                ".planora/jcef"
            )
        );

        // Use native window rendering for Swing integration
        builder.getCefSettings().windowless_rendering_enabled = false;

        // Initialize Chromium
        this.cefApp = builder.build();

        // Create browser client
        this.cefClient = this.cefApp.createClient();

        // Initialize JavaScript bridge
        this.javaScriptBridge = new JavaScriptBridge(this.cefClient);
        this.javaScriptBridge.initialize();

        // Create browser
        this.cefBrowser = this.cefClient.createBrowser(
            pageUrl.toExternalForm(),
            false,
            false
        );
    }

    // Get browser component
    public Component getBrowserComponent() {

        if (this.cefBrowser == null) {
            throw new IllegalStateException(
                "Browser has not been initialized."
            );
        }

        return this.cefBrowser.getUIComponent();
    }

    // Close browser
    public void close() {

        if (this.cefBrowser != null) {
            this.cefBrowser.close(true);
            this.cefBrowser = null;
        }

        if (this.javaScriptBridge != null) {
            this.javaScriptBridge.close();
            this.javaScriptBridge = null;
        }

        if (this.cefClient != null) {
            this.cefClient.dispose();
            this.cefClient = null;
        }

        if (this.cefApp != null) {
            this.cefApp.dispose();
            this.cefApp = null;
        }
    }
}