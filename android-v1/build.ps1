$ErrorActionPreference='Stop'
$r=Split-Path -Parent $MyInvocation.MyCommand.Path
$sdk=$env:ANDROID_HOME
if(-not $sdk){$sdk=$env:ANDROID_SDK_ROOT}
$bt=Join-Path $sdk 'build-tools\36.0.0'
$jar=Join-Path $sdk 'platforms\android-35\android.jar'
$jdk=Join-Path $env:JAVA_HOME 'bin'
$build="$r\build"
New-Item -ItemType Directory -Force "$build\gen","$build\classes","$build\dex","$r\..\Release" | Out-Null
function check {if($LASTEXITCODE -ne 0){throw "Build failed: $LASTEXITCODE"}}
& "$bt\aapt.exe" package -f -m -J "$build\gen" -M "$r\AndroidManifest.xml" -S "$r\res" -I $jar -F "$build\base.apk";check
$files=@(Get-ChildItem "$r\src","$build\gen" -Recurse -Filter '*.java' | ForEach-Object FullName)
& "$jdk\javac.exe" -encoding UTF-8 -source 8 -target 8 -classpath $jar -d "$build\classes" $files;check
$classes=@(Get-ChildItem "$build\classes" -Recurse -Filter '*.class' | ForEach-Object FullName)
& "$bt\d8.bat" --lib $jar --min-api 26 --output "$build\dex" $classes;check
Push-Location "$build\dex";try{& "$jdk\jar.exe" uf "$build\base.apk" classes.dex;check}finally{Pop-Location}
if(-not(Test-Path "$build\debug.keystore")){& "$jdk\keytool.exe" -genkeypair -keystore "$build\debug.keystore" -storepass android -alias lumo -keypass android -dname 'CN=Lumo Local Preview' -keyalg RSA -keysize 2048 -validity 10000;check}
& "$bt\apksigner.bat" sign --ks "$build\debug.keystore" --ks-pass pass:android --key-pass pass:android --out "$r\..\Release\Lumo-Android.apk" "$build\base.apk";check
& "$bt\apksigner.bat" verify --verbose "$r\..\Release\Lumo-Android.apk";check
& "$bt\zipalign.exe" -c -v 4 "$r\..\Release\Lumo-Android.apk";check
