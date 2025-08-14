#!/bin/bash

# Jacksonライブラリのパスを設定
JACKSON_LIBS="lib/jackson-core-2.17.1.jar:lib/jackson-annotations-2.17.1.jar:lib/jackson-databind-2.17.1.jar"

# クラスパスを設定（出力ディレクトリ + Jacksonライブラリ）
CLASSPATH="demo_Plain/out:$JACKSON_LIBS"

# 実行
java -cp "$CLASSPATH" com.example.plain.Main
