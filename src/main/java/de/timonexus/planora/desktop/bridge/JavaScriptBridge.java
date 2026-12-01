package de.timonexus.planora.desktop.bridge;

import org.cef.CefClient;
import org.cef.browser.CefMessageRouter;

import de.timonexus.planora.service.bridge.BridgeService;

public class JavaScriptBridge {

    // Attributes
    private final CefClient cefClient;
    private CefMessageRouter messageRouter;
    private final BridgeService bridgeService;

    // Constructor
    public JavaScriptBridge(CefClient nCefClient) {
        this.cefClient = nCefClient;
        this.bridgeService = new BridgeService();
    }
    // Initialize bridge
    public void initialize() {

        if (this.messageRouter != null) {
            throw new IllegalStateException(
                "JavaScriptBridge has already been initialized."
            );
        }

        this.messageRouter = CefMessageRouter.create(
            new CefMessageRouter.CefMessageRouterConfig(
                "planoraQuery",
                "planoraCancel"
            )
        );

        this.messageRouter.addHandler(
            new BridgeRequestHandler(this.bridgeService),
            true
        );

        this.cefClient.addMessageRouter(this.messageRouter);
    }

    // Close bridge
    public void close() {

        if (this.messageRouter == null) {
            return;
        }

        this.cefClient.removeMessageRouter(this.messageRouter);
        this.messageRouter.dispose();
        this.messageRouter = null;
    }
}