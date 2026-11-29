package de.timonexus.planora.desktop.bridge;

import org.cef.browser.CefBrowser;
import org.cef.browser.CefFrame;
import org.cef.callback.CefQueryCallback;
import org.cef.handler.CefMessageRouterHandlerAdapter;

import de.timonexus.planora.service.bridge.BridgeService;

public class BridgeRequestHandler extends CefMessageRouterHandlerAdapter {

    // Attributes
    private final BridgeService bridgeService;

    // Constructor
    public BridgeRequestHandler(BridgeService nBridgeService) {
        this.bridgeService = nBridgeService;
    }

    @Override
    public boolean onQuery(
        CefBrowser browser,
        CefFrame frame,
        long queryId,
        String request,
        boolean persistent,
        CefQueryCallback callback
    ) {
        if (!frame.isMain()) {
            return false;
        }

        System.out.println("[BridgeHandler] Request received.");

        String response = this.bridgeService.handleRequest(request);

        System.out.println("[BridgeHandler] Response: " + response);

        callback.success(response);

        System.out.println("[BridgeHandler] Response sent.");

        return true;
    }
}