#!/bin/bash
# E-Learning Platform - Build and Run Script

echo "╔═════════════════════════════════════════════╗"
echo "║   E-Learning Platform - Java Application   ║"
echo "╚═════════════════════════════════════════════╝"
echo ""

# Create output directory
mkdir -p out

echo "Compiling Java files..."
javac -d out src/models/*.java src/services/*.java src/utils/*.java src/ui/*.java ELearningApp.java

if [ $? -ne 0 ]; then
    echo ""
    echo "✗ Compilation failed!"
    exit 1
fi

echo "✓ Compilation successful!"
echo ""
echo "Running E-Learning Application..."
echo ""

java -cp out ELearningApp
