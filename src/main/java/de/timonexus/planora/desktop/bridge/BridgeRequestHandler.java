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

        String response = this.bridgeService.handleRequest(request);
        callback.success(response);
        return true;
    }
}