#!/bin/bash

# 出力ディレクトリを作成
mkdir -p demo_Plain/out

# Jacksonライブラリのパスを設定
JACKSON_LIBS="lib/jackson-core-2.17.1.jar:lib/jackson-annotations-2.17.1.jar:lib/jackson-databind-2.17.1.jar"

# コンパイル
javac -cp "$JACKSON_LIBS" -d demo_Plain/out demo_Plain/src/main/java/com/example/plain/Main.java

echo "コンパイル完了！"
