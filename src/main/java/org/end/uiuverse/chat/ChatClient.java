package org.end.uiuverse.chat;

import java.io.*;
import java.net.*;

public class ChatClient {
    private Socket socket;
    private PrintWriter out;
    private BufferedReader in;

    public void connect(String host, int port) throws IOException {
        socket = new Socket(host, port);
        out = new PrintWriter(socket.getOutputStream(), true);
        in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
    }

    public void send(String msg) {
        out.println(msg);
    }

    public void listen(ChatListener listener) {
        new Thread(() -> {
            String msg;
            try {
                while ((msg = in.readLine()) != null) {
                    listener.onMessage(msg);
                }
            } catch (IOException ignored) {}
        }).start();
    }

    public interface ChatListener {
        void onMessage(String msg);
    }

    public void close() throws IOException {
        socket.close();
    }
}