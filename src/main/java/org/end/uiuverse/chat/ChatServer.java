package org.end.uiuverse.chat;

import java.io.*;
import java.net.*;
import java.util.*;
import java.util.concurrent.*;

public class ChatServer {
    private final int port = 5000;
    private final Set<ClientHandler> clients = ConcurrentHashMap.newKeySet();

    public void start() throws IOException {
        ServerSocket serverSocket = new ServerSocket(port);
        System.out.println("ChatServer running on port " + port);
        while (true) {
            Socket socket = serverSocket.accept();
            ClientHandler handler = new ClientHandler(socket, this);
            clients.add(handler);
            new Thread(handler).start();
        }
    }

    void broadcast(String msg, ClientHandler sender) {
        for (ClientHandler client : clients) {
            if (client != sender) client.send(msg);
        }
    }

    class ClientHandler implements Runnable {
        private Socket socket;
        private PrintWriter out;
        private BufferedReader in;
        private ChatServer server;

        ClientHandler(Socket socket, ChatServer server) throws IOException {
            this.socket = socket;
            this.server = server;
            this.out = new PrintWriter(socket.getOutputStream(), true);
            this.in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        }

        public void send(String msg) {
            out.println(msg);
        }

        @Override
        public void run() {
            String msg;
            try {
                while ((msg = in.readLine()) != null) {
                    server.broadcast(msg, this);
                }
            } catch (IOException ignored) {}
            finally {
                try { socket.close(); } catch (IOException ignored) {}
                server.clients.remove(this);
            }
        }
    }

    public static void main(String[] args) throws IOException {
        new ChatServer().start();
    }
}