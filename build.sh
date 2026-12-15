#!/bin/bash
set -eu
cd "$(dirname "$0")"
: "${ANDROID_JAR:?Set ANDROID_JAR to the platform android.jar}"
: "${BUILD_TOOLS:?Set BUILD_TOOLS to Android SDK build-tools 35.0.0}"
: "${KEYSTORE:?Supply your PKCS12 key path}"
: "${PASSFILE:?Supply the password file path}"
export PATH="$JAVA_HOME/bin:$BUILD_TOOLS:$PATH"
D=$(mktemp -d)
trap 'rm -rf "$D"' EXIT
mkdir -p "$D/res/drawable-nodpi" "$D/assets" "$D/classes"
cp mascot.png "$D/res/drawable-nodpi/"
cp index.html "$D/assets/"
aapt2 compile --dir "$D/res" -o "$D/res.zip"
aapt2 link -I "$ANDROID_JAR" --manifest AndroidManifest.xml -A "$D/assets" -o "$D/app.apk" "$D/res.zip"
javac --release 8 -cp "$ANDROID_JAR" -d "$D/classes" MainActivity.java
jar cf "$D/classes.jar" -C "$D/classes" .
d8 --lib "$ANDROID_JAR" --min-api 26 --output "$D" "$D/classes.jar"
(cd "$D" && zip -q app.apk classes.dex)
zipalign -f 4 "$D/app.apk" "$D/aligned.apk"
apksigner sign --ks "$KEYSTORE" --ks-pass file:"$PASSFILE" --v4-signing-enabled false --out Are-You-A-Robot.apk "$D/aligned.apk"
apksigner verify --verbose Are-You-A-Robot.apk
