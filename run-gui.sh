#!/bin/bash

# Run the GUI version of the Weather Application

echo "Starting Java Weather GUI Application..."

# Check if classes are compiled
if [ ! -d "build/classes" ]; then
    echo "Classes not found. Please run ./build.sh first"
    exit 1
fi

# Run the GUI application
java -cp "build/classes:lib/*" com.weather.WeatherAppGUI
