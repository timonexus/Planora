package de.timonexus.planora.desktop;

import java.awt.Component;
import java.io.File;
import java.net.URL;
import java.util.function.Consumer;

import org.cef.CefApp;
import org.cef.CefClient;
import org.cef.browser.CefBrowser;
import org.cef.browser.CefFrame;
import org.cef.callback.CefContextMenuParams;
import org.cef.callback.CefMenuModel;
import org.cef.handler.CefContextMenuHandlerAdapter;
import org.cef.handler.CefDisplayHandlerAdapter;

import de.timonexus.planora.desktop.bridge.JavaScriptBridge;

import org.cef.CefSettings;

import me.friwi.jcefmaven.CefAppBuilder;
import me.friwi.jcefmaven.MavenCefAppHandlerAdapter;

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
        initialize(pageUrl, status -> { });
    }

    public void initialize(URL pageUrl, Consumer<String> statusListener) throws Exception {

        if (this.cefApp != null) {
            throw new IllegalStateException(
                "Browser has already been initialized."
            );
        }

        File planoraDirectory = new File(System.getProperty("user.home"), ".planora");

        CefAppBuilder builder = new CefAppBuilder();

        // Store native browser files outside the project directory
        builder.setInstallDir(new File(planoraDirectory, "jcef"));

        // Shows the (one time) download of Chromium
        builder.setProgressHandler((state, percent) -> {
            String text = switch (state) {
                case LOCATING -> "Browser wird gesucht …";
                case DOWNLOADING -> percent >= 0
                    ? "Browser wird heruntergeladen … " + Math.round(percent) + " %"
                    : "Browser wird heruntergeladen …";
                case EXTRACTING -> "Browser wird entpackt …";
                case INSTALL -> "Browser wird installiert …";
                default -> "Planora wird gestartet …";
            };

            statusListener.accept(text);
        });

        // Quit the JVM as soon as Chromium has shut down
        builder.setAppHandler(new MavenCefAppHandlerAdapter() {
            @Override
            public void stateHasChanged(CefApp.CefAppState state) {
                if (state == CefApp.CefAppState.TERMINATED) {
                    System.exit(0);
                }
            }
        });

        CefSettings settings = builder.getCefSettings();

        // Use native window rendering for Swing integration
        settings.windowless_rendering_enabled = false;
        settings.cache_path = new File(planoraDirectory, "cache").getAbsolutePath();
        settings.root_cache_path = settings.cache_path;
        settings.log_file = new File(planoraDirectory, "chromium.log").getAbsolutePath();
        settings.log_severity = CefSettings.LogSeverity.LOGSEVERITY_WARNING;
        settings.locale = "de";

        // Initialize Chromium
        this.cefApp = builder.build();



        // Create browser client
        this.cefClient = this.cefApp.createClient();

    
        this.cefClient.addDisplayHandler(new CefDisplayHandlerAdapter() {

            @Override
            public boolean onConsoleMessage(
                    CefBrowser browser,
                    CefSettings.LogSeverity level,
                    String message,
                    String source,
                    int line) {

                System.out.println(
                    "[JavaScript Console] "
                    + level + " | "
                    + message + " | "
                    + source + ":" + line
                );

                return false;
            }
        });



        // Hide the browser context menu (Back, Reload, Inspect ...) except in text fields
        this.cefClient.addContextMenuHandler(new CefContextMenuHandlerAdapter() {
            @Override
            public void onBeforeContextMenu(
                CefBrowser browser,
                CefFrame frame,
                CefContextMenuParams params,
                CefMenuModel model
            ) {
                if (!params.isEditable()) {
                    model.clear();
                }
            }
        });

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