#!/usr/bin/env bash
# 等价复现 build.ps1：用 aapt + javac + d8 + apksigner 从 Java 源码构建 APK
set -euo pipefail
here="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
sdk="${ANDROID_HOME:-${ANDROID_SDK_ROOT:-}}"
if [ -z "$sdk" ]; then echo "ANDROID_HOME not set"; exit 1; fi
sdk="$(cd "$sdk" && pwd)"
BT_VER="${BT_VER:-$(ls "$sdk/build-tools" | sort -V | tail -1)}"
bt="$sdk/build-tools/$BT_VER"
PLATFORM_VER="${PLATFORM_VER:-$(ls "$sdk/platforms" | grep '^android-' | sort -V | tail -1)}"
jar="$sdk/platforms/$PLATFORM_VER/android.jar"
echo "Using build-tools: $BT_VER, platform: $PLATFORM_VER"
build="$here/build"
mkdir -p "$build/gen" "$build/classes" "$build/dex" "$here/../Release"

echo "[1/6] aapt package"
"$bt/aapt" package -f -m -J "$build/gen" -M "$here/AndroidManifest.xml" -S "$here/res" -I "$jar" -F "$build/base.apk"

echo "[2/6] javac compile"
find "$here/src" "$build/gen" -name '*.java' -print > "$build/sources.txt"
javac -encoding UTF-8 -source 8 -target 8 -classpath "$jar" -d "$build/classes" @"$build/sources.txt"

echo "[3/6] d8 dex"
find "$build/classes" -name '*.class' -print > "$build/classes.txt"
"$bt/d8" --lib "$jar" --min-api 26 --output "$build/dex" @"$build/classes.txt"

echo "[4/6] pack classes.dex"
( cd "$build/dex" && jar uf "$build/base.apk" classes.dex )

echo "[5/6] sign"
if [ ! -f "$build/debug.keystore" ]; then
  keytool -genkeypair -keystore "$build/debug.keystore" -storepass android -alias lumo -keypass android \
    -dname 'CN=Lumo Local Preview' -keyalg RSA -keysize 2048 -validity 10000
fi
"$bt/apksigner" sign --ks "$build/debug.keystore" --ks-pass pass:android --key-pass pass:android \
  --out "$here/../Release/Lumo-Android.apk" "$build/base.apk"

echo "[6/6] verify"
"$bt/apksigner" verify --verbose "$here/../Release/Lumo-Android.apk"
"$bt/zipalign" -c -v 4 "$here/../Release/Lumo-Android.apk"
echo "BUILD OK: $here/../Release/Lumo-Android.apk"
