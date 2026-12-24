param(
    [string]$ToolsJar = $env:MAINCHICKTVOS_TOOLS_JAR,
    [string]$PlatformJar = $env:MAINCHICKTVOS_ANDROID_JAR,
    [string]$BuildTools = $env:MAINCHICKTVOS_BUILD_TOOLS,
    [string]$SigningKey = '',
    [switch]$SkipSign,
    [ValidateSet('com.ansub.tvnext','com.ansub.tvtest')][string]$PackageName='com.ansub.tvnext'
)
$ErrorActionPreference='Stop'
$r=$PSScriptRoot
$env:MAINCHICKTVOS_PACKAGE_NAME=$PackageName
if(!$ToolsJar -or !(Test-Path -LiteralPath $ToolsJar)){throw 'Set MAINCHICKTVOS_TOOLS_JAR to the JADX headless all-in-one jar (with smali and D8).'}
if(!$PlatformJar -or !(Test-Path -LiteralPath $PlatformJar)){throw 'Set MAINCHICKTVOS_ANDROID_JAR to Android API 34 android.jar.'}
if(!$BuildTools -or !(Test-Path -LiteralPath (Join-Path $BuildTools 'zipalign.exe'))){throw 'Set MAINCHICKTVOS_BUILD_TOOLS to the Android SDK build-tools directory.'}
function Run($exe,[string[]]$argsList){& $exe @argsList;if($LASTEXITCODE){throw "$exe failed ($LASTEXITCODE)"}}
Run 'python' @("$r\patch.py")
Run 'java' @('-cp',$ToolsJar,"$r\DexPatch.java",'assemble',"$r\smali-v4","$r\classes-patched.dex")
$src="$r\module\testsrc"; $classes="$r\module\buildclasses"; $dex="$r\module\dex"
New-Item -ItemType Directory -Force $src,$classes,$dex | Out-Null
foreach($j in Get-ChildItem "$r\module" -Filter '*.java'){
  [IO.File]::WriteAllText((Join-Path $src $j.Name),([IO.File]::ReadAllText($j.FullName).TrimStart([char]0xfeff).Replace('com.ansub.tvhome',$PackageName)),[Text.UTF8Encoding]::new($false))
}
Run 'javac' (@('--release','8','-classpath',$PlatformJar,'-d',$classes)+@(Get-ChildItem $src -Filter '*.java'|ForEach-Object FullName))
Run 'java' (@('-cp',$ToolsJar,'com.android.tools.r8.D8','--min-api','21','--lib',$PlatformJar,'--output',$dex)+@(Get-ChildItem $classes -Recurse -Filter '*.class'|ForEach-Object FullName))
Run 'python' @("$r\patch.py",'official','package')
Run (Join-Path $BuildTools 'zipalign.exe') @('-f','4',"$r\v4-unsigned.apk","$r\v4-aligned.apk")
if(!$SkipSign -and $SigningKey){
    if(!$env:MAINCHICKTVOS_KEYSTORE_PASSWORD -or !$env:MAINCHICKTVOS_KEY_PASSWORD){throw 'Set signing password environment variables locally. Never commit them.'}
    Run (Join-Path $BuildTools 'apksigner.bat') @('sign','--ks',$SigningKey,'--ks-pass','env:MAINCHICKTVOS_KEYSTORE_PASSWORD','--key-pass','env:MAINCHICKTVOS_KEY_PASSWORD','--out',"$r\MainChickTVOS-V4.apk","$r\v4-aligned.apk")
    Run (Join-Path $BuildTools 'apksigner.bat') @('verify',"$r\MainChickTVOS-V4.apk")
    Write-Output "Signed APK: $r\MainChickTVOS-V4.apk"
}else{Write-Output "Aligned unsigned APK: $r\v4-aligned.apk"}

