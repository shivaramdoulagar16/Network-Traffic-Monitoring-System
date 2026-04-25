#!/bin/bash
# ============================================================
#  Network Traffic Monitoring System — Build & Run Script
#  Run this from inside the NetworkTrafficSystem/ folder
# ============================================================

set -e

JAR_NAME="mysql-connector-j-8.0.33.jar"
LIB_DIR="lib"
SRC_DIR="src"
OUT_DIR="out"

echo "========================================"
echo "  NTMS — Build & Run"
echo "========================================"

# ── Step 1: Check Java ──────────────────────────────────────
if ! command -v javac &>/dev/null; then
    echo "ERROR: Java not found. Install JDK from https://adoptium.net"
    exit 1
fi
echo "✓ Java found: $(java -version 2>&1 | head -1)"

# ── Step 2: Check for JDBC connector ───────────────────────
if [ ! -f "$LIB_DIR/$JAR_NAME" ]; then
    echo ""
    echo "MySQL JDBC driver not found at $LIB_DIR/$JAR_NAME"
    echo "Downloading it now..."
    mkdir -p "$LIB_DIR"
    curl -L "https://repo1.maven.org/maven2/com/mysql/mysql-connector-j/8.0.33/mysql-connector-j-8.0.33.jar" \
         -o "$LIB_DIR/$JAR_NAME"
    echo "✓ Driver downloaded."
fi

# ── Step 3: Compile ─────────────────────────────────────────
echo ""
echo "Compiling source files..."
mkdir -p "$OUT_DIR"
find "$SRC_DIR" -name "*.java" > sources.txt
javac -cp "$LIB_DIR/$JAR_NAME" -d "$OUT_DIR" @sources.txt
rm sources.txt
echo "✓ Compilation successful."

# ── Step 4: Run ─────────────────────────────────────────────
echo ""
echo "Launching NTMS application..."
java -cp "$OUT_DIR:$LIB_DIR/$JAR_NAME" com.ntms.Main
