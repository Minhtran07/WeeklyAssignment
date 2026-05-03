ROOT_DIR=$(pwd)
SRC_DIR="$ROOT_DIR/src"
BUILD_DIR="$ROOT_DIR/build"
LIB_DIR="$ROOT_DIR/lib"
mkdir -p "$BUILD_DIR" "$LIB_DIR"

# Tải JUnit 5 nếu chưa có
JUNIT_JAR="$LIB_DIR/junit-platform-console-standalone-1.10.2.jar"
if [ \! -f "$JUNIT_JAR" ]; then
    echo "Downloading JUnit 5..."
    curl -sL "https://repo1.maven.org/maven2/org/junit/platform/junit-platform-console-standalone/1.10.2/junit-platform-console-standalone-1.10.2.jar" -o "$JUNIT_JAR"
fi

javac -cp "$JUNIT_JAR" -d "$BUILD_DIR" "$SRC_DIR"/*.java
java -jar "$JUNIT_JAR" --class-path "$BUILD_DIR" --scan-class-path
