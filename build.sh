#!/bin/bash
# Build script untuk SIAcademic

echo "==============================================="
echo "SIAcademic - Build Script"
echo "==============================================="

# Create bin directory
mkdir -p bin

echo "Compiling Java source files..."
javac -d bin -sourcepath src/main/java -cp "lib/*" src/main/java/com/siakademik/**/*.java

if [ $? -eq 0 ]; then
    echo "✓ Compilation successful!"
    echo ""
    echo "To run the application, use:"
    echo "java -cp bin:lib/* com.siakademik.main.Main"
else
    echo "✗ Compilation failed!"
    exit 1
fi

