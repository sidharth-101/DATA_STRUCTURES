@echo off
title GourmetReserve DSA - 26MCC1L211
echo ===============================================================================
echo   26MCC1L211: DATA STRUCTURES AND ALGORITHMS PRACTICAL PROJECT
echo   TOPIC: RESTAURANT RESERVATION ^& ALLOCATION SYSTEM (PURE JAVA)
echo ===============================================================================
echo.
echo [1/3] Compiling Java codebase...
if not exist bin mkdir bin
javac -d bin -sourcepath src/main/java src/main/java/com/restaurant/dsa/Main.java
if %errorlevel% neq 0 (
    echo [ERROR] Compilation failed. Please ensure JDK/javac is installed.
    pause
    exit /b %errorlevel%
)

echo.
echo [2/3] Running automated test suite for all 4 DSA phases...
java -cp bin com.restaurant.dsa.Main --test

echo.
echo [3/3] Launching Web Application and Embedded Java Server on Port 8080...
start http://localhost:8080
java -cp bin com.restaurant.dsa.Main
pause
