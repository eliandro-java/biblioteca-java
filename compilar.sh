#!/bin/bash
echo "Compilando o projeto..."
javac -d bin -sourcepath src/main/java src/main/java/com/biblioteca/Main.java
if [ $? -eq 0 ]; then
    echo "✓ Compilação concluída com sucesso!"
else
    echo "✗ Erro na compilação!"
    exit 1
fi
