#!/bin/bash

# Java Weather App Build Script
# This script downloads dependencies and compiles the project without Maven

echo "Building Java Weather Application..."

# Create directories
mkdir -p lib
mkdir -p build/classes

# Download org.json JAR if it doesn't exist
if [ ! -f "lib/json-20231013.jar" ]; then
    echo "Downloading org.json library..."
    curl -L -o lib/json-20231013.jar https://repo1.maven.org/maven2/org/json/json/20231013/json-20231013.jar
    
    if [ $? -ne 0 ]; then
        echo "Failed to download org.json library. Please download it manually from:"
        echo "https://repo1.maven.org/maven2/org/json/json/20231013/json-20231013.jar"
        echo "and place it in the lib/ directory"
        exit 1
    fi
    echo "Successfully downloaded org.json library"
fi

# Compile all Java files
echo "Compiling Java source files..."
find src/main/java -name "*.java" -print0 | xargs -0 javac -cp "lib/*" -d build/classes

if [ $? -eq 0 ]; then
    echo "Compilation successful!"
    echo ""
    echo "To run the console application:"
    echo "  ./run-console.sh"
    echo ""
    echo "To run the GUI application:"
    echo "  ./run-gui.sh"
    echo ""
    echo "Note: Don't forget to set your OpenWeatherMap API key in WeatherService.java before running!"
else
    echo "Compilation failed!"
    exit 1
fi
