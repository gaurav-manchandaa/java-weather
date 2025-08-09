#!/bin/bash

# Run the console version of the Weather Application

echo "Starting Java Weather Console Application..."

# Check if classes are compiled
if [ ! -d "build/classes" ]; then
    echo "Classes not found. Please run ./build.sh first"
    exit 1
fi

# Run the console application
java -cp "build/classes:lib/*" com.weather.WeatherAppConsole
