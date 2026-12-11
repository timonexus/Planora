package de.timonexus.planora.version2.desktop.bridge;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import org.cef.browser.CefBrowser;
import org.cef.browser.CefFrame;
import org.cef.callback.CefQueryCallback;
import org.cef.handler.CefMessageRouterHandlerAdapter;

import de.timonexus.planora.database.Database;
import de.timonexus.planora.version2.services.bridge.BridgeService;

public class BridgeRequestHandler extends CefMessageRouterHandlerAdapter{
    
    // attributes
    private final BridgeService bridgeService;
    private final ExecutorService executor = Executors.newSingleThreadExecutor(runnable -> {
        Thread thread = new Thread(runnable, "planora-bridge");
        thread.setDaemon(true);
        return thread;
    });

    // constructor
    public BridgeRequestHandler(BridgeService nBridgeService){
        this.bridgeService = nBridgeService;
    }

    @Override
    public boolean onQuery(
        CefBrowser nBrowser,
        CefFrame nFrame,
        long nQueryId,
        String nRequest,
        boolean nPersistent,
        CefQueryCallback nCallback
    ) {
        if (!nFrame.isMain()) {
            return false;
        }

        this.executor.execute(() -> {
            Thread thread = Thread.currentThread();

            ClassLoader originalClassLoader =
                thread.getContextClassLoader();

            try {
                thread.setContextClassLoader(
                    Database.class.getClassLoader()
                );

                nCallback.success(
                    this.bridgeService.handleRequest(nRequest)
                );

            } catch (Exception e) {
                e.printStackTrace();
                nCallback.failure(500, "Internal error");

            } finally {
                thread.setContextClassLoader(originalClassLoader);
            }
        });

        return true;
    }

    public void close(){
        this.executor.shutdownNow();
    }

}
