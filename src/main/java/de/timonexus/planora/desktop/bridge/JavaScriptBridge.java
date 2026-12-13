package de.timonexus.planora.desktop.bridge;

import org.cef.CefClient;
import org.cef.browser.CefMessageRouter;

import de.timonexus.planora.services.bridge.BridgeService;
import de.timonexus.planora.services.bridge.PlanoraApi;

public class JavaScriptBridge {
    
    // attributes
    private final CefClient cefClient;
    private final BridgeService bridgeService;
    private CefMessageRouter messageRouter;
    private BridgeRequestHandler requestHandler;

    // constructor
    public JavaScriptBridge(CefClient nCefClient){
        this(nCefClient, createDefaultBridgeService());
    }
    public JavaScriptBridge(CefClient nCefClient, BridgeService nBridgeService){
        this.cefClient = nCefClient;
        this.bridgeService = nBridgeService;
    }

    
    private static BridgeService createDefaultBridgeService(){
        BridgeService service = new BridgeService();
        new PlanoraApi().register(service);
        return service;
    }

    public void initialize(){
        if(this.messageRouter != null) throw new IllegalStateException("JavaScriptBridge has already been initialized");

        this.messageRouter = CefMessageRouter.create(new CefMessageRouter.CefMessageRouterConfig("planoraQuery", "planoraCancel"));
        this.requestHandler = new BridgeRequestHandler(this.bridgeService);
        this.messageRouter.addHandler(this.requestHandler, true);
        this.cefClient.addMessageRouter(this.messageRouter);
    }

    public void close(){
        if(this.messageRouter == null) return;

        this.cefClient.removeMessageRouter(this.messageRouter);
        this.messageRouter.dispose();
        this.messageRouter = null;

        if(requestHandler != null){
            this.requestHandler.close();
            this.requestHandler = null;
        }
    }
}
