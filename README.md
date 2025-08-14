# Maven + Spring Boot vs 純粋Java 比較分析

## 概要

このプロジェクトでは、同じ機能を持つWeb APIを2つの異なるアプローチで実装し、Maven + Spring Bootの利点を実証している。

- **demo_Plain**: 純粋なJava + HttpServer（手動実装）
- **demo_boot**: Maven + Spring Boot（自動化）

## プロジェクト構造

### demo_Plain（純粋Java）
```
demo_Plain/
├── src/main/java/com/example/plain/
│   ├── Application.java (起動クラス)
│   └── HelloController.java (コントローラー)
├── out/ (コンパイル済みクラス)
└── lib/ (外部ライブラリ - 手動管理)
```

### demo_boot（Maven + Spring Boot）
```
demo_boot/
├── pom.xml (設定ファイル)
├── src/main/java/com/example/demo/
│   ├── DemoApplication.java (起動クラス)
│   └── HelloController.java (コントローラー)
└── target/ (Mavenビルド成果物)
```

## 実装比較

### 起動クラス

#### demo_Plain（手動実装）
```java
public class Application {
    public static void main(String[] args) throws Exception {
        int port = 8081;
        HttpServer server = HttpServer.create(new InetSocketAddress(port), 0);
        
        setupRoutes(server);
        
        server.setExecutor(null);
        server.start();
        System.out.println("Server started on http://localhost:" + port);
    }
    
    private static void setupRoutes(HttpServer server) {
        HelloController.setupRoutes(server);
    }
}
```

#### demo_boot（Spring Boot自動化）
```java
@SpringBootApplication
public class DemoApplication {
    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }
}
```

### コントローラー

#### demo_Plain（手動実装）
```java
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
}
```

#### demo_boot（アノテーションベース）
```java
@RestController
public class HelloController {
    @GetMapping("/hello")
    public Hello hello() {
        return new Hello("Hello, World!");
    }
}
```

## 設定ファイルの重要性

### pom.xmlの役割

```xml
<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0"
         xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0
                             http://maven.apache.org/xsd/maven-4.0.0.xsd">
    <modelVersion>4.0.0</modelVersion>

    <groupId>com.example</groupId>
    <artifactId>demo-boot</artifactId>
    <version>0.0.1-SNAPSHOT</version>

    <parent>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-parent</artifactId>
        <version>3.3.2</version>
        <relativePath/>
    </parent>

    <properties>
        <java.version>17</java.version>
    </properties>

    <dependencies>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-web</artifactId>
        </dependency>
    </dependencies>

    <build>
        <plugins>
            <plugin>
                <groupId>org.springframework.boot</groupId>
                <artifactId>spring-boot-maven-plugin</artifactId>
            </plugin>
        </plugins>
    </build>
</project>
```

### 設定ファイルの利点

1. **プロジェクト情報の可視化**
   - プロジェクト名、バージョン、Javaバージョンが一目で分かる
   - 技術スタックが明確

2. **依存関係の自動管理**
   - 手動ダウンロード不要
   - バージョン互換性の自動保証

3. **ビルドプロセスの標準化**
   - 標準的なMavenコマンドでビルド
   - 実行可能JARファイルの自動生成

## 開発・保守・運用での差異

### 開発段階

| 項目 | demo_Plain | demo_boot |
|------|------------|-----------|
| **初期セットアップ** | 2-3時間 | 10分 |
| **新機能追加** | 4-6時間 | 1-2時間 |
| **テスト実装** | 2-3時間 | 30分 |
| **ドキュメント作成** | 1-2時間 | 設定ファイルで一部自動化 |

### 保守段階

| 項目 | demo_Plain | demo_boot |
|------|------------|-----------|
| **依存関係更新** | 2-3時間 | 10分 |
| **設定変更** | 1-2時間 | 5分 |
| **バグ修正** | 3-4時間 | 1-2時間 |
| **セキュリティパッチ** | 手動対応 | 設定ファイルで管理 |

### 運用段階

| 項目 | demo_Plain | demo_boot |
|------|------------|-----------|
| **デプロイメント** | 1-2時間 | 10分 |
| **監視設定** | 手動実装 | 設定ファイルで簡素化 |
| **スケーリング** | 手動管理 | 設定ファイルで管理 |
| **トラブルシューティング** | 手動分析 | ログ機能で簡素化 |

## 技術的な実現方法

### 2つのファイル分離の実現

#### demo_Plain（手動ルーティング）
```java
// 起動クラスからコントローラーへの委譲
private static void setupRoutes(HttpServer server) {
    HelloController.setupRoutes(server);
}

// コントローラーでの手動ルーティング登録
public static void setupRoutes(HttpServer server) {
    server.createContext("/hello", HelloController::handleHello);
}
```

#### demo_boot（アノテーションベース）
```java
// アノテーションによる自動ルーティング
@RestController
public class HelloController {
    @GetMapping("/hello")
    public Hello hello() {
        return new Hello("Hello, World!");
    }
}
```

## 実行方法

### demo_Plain
```bash
# コンパイル
javac -cp ".:../lib/*" src/main/java/com/example/plain/*.java -d out/

# 実行
java -cp "out:../lib/*" com.example.plain.Application

# テスト
curl http://localhost:8081/hello
```

### demo_boot
```bash
# コンパイル・実行
mvn spring-boot:run

# テスト
curl http://localhost:8080/hello
```

## 主要なメリット

### 1. 開発効率の向上
- 初期セットアップ時間の短縮
- 新機能開発時間の短縮
- テスト実装時間の短縮

### 2. 保守性の改善
- 依存関係の自動管理
- 設定の外部化
- バージョン管理の一元化

### 3. 運用の自動化
- 単一JARファイルでのデプロイ
- 監視設定の簡素化
- コンテナ化対応

### 4. チーム開発の効率化
- 業界標準のフレームワーク
- 豊富なドキュメント
- IDE、CI/CDとの統合

## 結論

Maven + Spring Bootは、開発・保守・運用の各段階で効率化を実現するアプローチである。

### 設定ファイル（pom.xml）の重要性
- プロジェクト情報の可視化
- 依存関係の自動管理
- ビルドプロセスの標準化
- チーム開発での情報共有

### 実装の簡潔さ
- アノテーションベースの宣言的プログラミング
- ボイラープレートコードの削減
- 責任の分離
- 拡張性の確保

この比較により、Maven + Spring Bootの利点を確認する事が出来た。
