# Maven Spring Boot プロジェクト

このプロジェクトは、Javaを使用したHTTPサーバーの実装例です。

## プロジェクト構造

```
maven_springboot/
├── demo_Plain/
│   ├── src/
│   │   └── main/
│   │       └── java/
│   │           └── com/
│   │               └── example/
│   │                   └── plain/
│   │                       └── Main.java
│   └── out/
└── README.md
```

## 実行方法

### 1. コンパイル
```bash
mkdir -p demo_Plain/out
javac -d demo_Plain/out demo_Plain/src/main/java/com/example/plain/Main.java
```

### 2. 実行
```bash
java -cp demo_Plain/out com.example.plain.Main
```

### 3. アクセス
サーバーが起動したら、以下のURLでアクセスできます：
- http://localhost:8080/hello

## 機能

- ポート8080でHTTPサーバーを起動
- `/hello` エンドポイントでJSONレスポンスを返す
- レスポンス形式: `{"message":"Hello, World!"}`

## 技術スタック

- Java 11+
- Java標準ライブラリ（com.sun.net.httpserver）
