# Maven Spring Boot プロジェクト

このプロジェクトは、Javaを使用したHTTPサーバーの実装例です。

## プロジェクト構造

```
maven_springboot/
├── demo_Plain/
│   └── src/
│       └── main/
│           └── java/
│               └── com/
│                   └── example/
│                       └── plain/
│                           └── Main.java
├── lib/
│   ├── jackson-core-2.17.1.jar
│   ├── jackson-annotations-2.17.1.jar
│   └── jackson-databind-2.17.1.jar
├── compile.sh
├── run.sh
└── README.md
```

## 実行方法

### 手動コンパイル・実行（Jacksonライブラリ使用）
```bash
# コンパイル
./compile.sh

# 実行
./run.sh
```

### 手動でコマンド実行
```bash
# コンパイル
mkdir -p demo_Plain/out
javac -cp "lib/jackson-core-2.17.1.jar:lib/jackson-annotations-2.17.1.jar:lib/jackson-databind-2.17.1.jar" -d demo_Plain/out demo_Plain/src/main/java/com/example/plain/Main.java

# 実行
java -cp "demo_Plain/out:lib/jackson-core-2.17.1.jar:lib/jackson-annotations-2.17.1.jar:lib/jackson-databind-2.17.1.jar" com.example.plain.Main
```

### 3. アクセス
サーバーが起動したら、以下のURLでアクセスできます：
- http://localhost:8081/hello

## 機能

- ポート8080でHTTPサーバーを起動
- `/hello` エンドポイントでJSONレスポンスを返す
- レスポンス形式: `{"message":"Hello, World!"}`

## 技術スタック

- Java 11+
- Java標準ライブラリ（com.sun.net.httpserver）
