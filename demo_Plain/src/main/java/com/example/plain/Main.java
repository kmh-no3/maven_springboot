package com.example.plain;

import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpExchange;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;

public class Main {
    public static void main(String[] args) throws IOException {
        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);
        server.createContext("/hello", Main::handleHello);
        server.setExecutor(null);
        System.out.println("Server started on http://localhost:8080");
        server.start();
    }

    private static void handleHello(HttpExchange exchange) throws IOException {
        String response = "{\"message\":\"Hello, World!\"}";
        byte[] bytes = response.getBytes();
        exchange.getResponseHeaders().add("Content-Type", "application/json; charset=UTF-8");
        exchange.sendResponseHeaders(200, bytes.length);
        try (OutputStream os = exchange.getResponseBody()) {
            os.write(bytes);
        }
    }    
}
