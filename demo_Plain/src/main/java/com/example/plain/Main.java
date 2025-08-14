package com.example.plain;

import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpExchange;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;

public class Main {

    static class Hello {
        public String message;
        public Hello(String message) { this.message = message; }
    }

    private static final ObjectMapper MAPPER = new ObjectMapper();
    
    public static void main(String[] args) throws IOException {
        int port = 8081; // ポートを8081に変更
        HttpServer server = HttpServer.create(new InetSocketAddress(port), 0);
        server.createContext("/hello", Main::handleHello);
        server.setExecutor(null);
        System.out.println("Server started on http://localhost:" + port);
        server.start();
    }

    private static void handleHello(HttpExchange exchange) throws IOException {
        Hello hello = new Hello("Hello, World!");
        byte[] bytes = MAPPER.writeValueAsBytes(hello);

        exchange.getResponseHeaders().add("Content-Type", "application/json; charset=UTF-8");
        exchange.sendResponseHeaders(200, bytes.length);
        try (OutputStream os = exchange.getResponseBody()) {
            os.write(bytes);
        }
    }    
}
