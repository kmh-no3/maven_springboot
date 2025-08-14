package com.example.plain;

import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;

public class Application {
    public static void main(String[] args) throws Exception {
        // サーバーの初期化
        int port = 8081;
        HttpServer server = HttpServer.create(new InetSocketAddress(port), 0);
        
        // ルーティングの設定
        setupRoutes(server);
        
        // サーバー起動
        server.setExecutor(null);
        server.start();
        System.out.println("Server started on http://localhost:" + port);
    }
    
    private static void setupRoutes(HttpServer server) {
        // コントローラーにルーティングを委譲
        HelloController.setupRoutes(server);
        // 将来的に他のコントローラーも追加可能
        // UserController.setupRoutes(server);
        // ProductController.setupRoutes(server);
    }
}
