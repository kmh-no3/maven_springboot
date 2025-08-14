package com.example.plain;

import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpExchange;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.IOException;
import java.io.OutputStream;

public class HelloController {
    private static final ObjectMapper MAPPER = new ObjectMapper();
    
    public static void setupRoutes(HttpServer server) {
        server.createContext("/hello", HelloController::handleHello);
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
    
    static class Hello {
        public String message;
        public Hello(String message) { this.message = message; }
    }
}
