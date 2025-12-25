package api;

import org.java_websocket.client.WebSocketClient;
import org.java_websocket.handshake.ServerHandshake;
import java.net.URI;
import java.util.function.Consumer;

public class WebSocketClientHandler extends WebSocketClient {

    private final Consumer<String> handler;

    public WebSocketClientHandler(URI uri, Consumer<String> handler) {
        super(uri);
        this.handler = handler;
    }

    @Override
    public void onOpen(ServerHandshake handshake) {
        System.out.println("WebSocket connected");
    }

    @Override
    public void onMessage(String message) {
        handler.accept(message);
    }

    @Override
    public void onClose(int code, String reason, boolean remote) {
        System.out.println("WebSocket closed: " + reason);
    }

    @Override
    public void onError(Exception ex) {
        ex.printStackTrace();
    }
}
