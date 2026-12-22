$ErrorActionPreference = 'Stop'
$jdk = 'C:\Java\jdk-21.0.3+9'
if ($env:JAVA_HOME -and (Test-Path "$env:JAVA_HOME\bin\jlink.exe")) { $jdk = $env:JAVA_HOME }
if (!(Test-Path "$jdk\bin\jlink.exe")) { throw 'Set JAVA_HOME to a Windows x64 JDK 21.' }
if (!(Select-String -Quiet -Path "$jdk\release" -Pattern '^JAVA_VERSION="21[."]') -or
    !(Select-String -Quiet -Path "$jdk\release" -Pattern '^OS_ARCH="(x86_64|amd64)"')) {
    throw 'Set JAVA_HOME to a Windows x64 JDK 21.'
}
$dist = Join-Path $PSScriptRoot 'dist'
$stage = Join-Path $dist ([guid]::NewGuid().ToString())
$app = Join-Path $stage 'Wuzhang'
$classes = Join-Path $stage 'classes'
$zip = Join-Path $dist 'Wuzhang-Windows-x64.zip'
New-Item -ItemType Directory -Path $app, $classes | Out-Null
try {
    $sources = (Get-ChildItem "$PSScriptRoot\story" -Recurse -Filter '*.java').FullName
    & "$jdk\bin\javac.exe" --release 21 -encoding UTF-8 -d $classes $sources
    if ($LASTEXITCODE) { throw 'Compilation failed' }
    & "$jdk\bin\jar.exe" --create --file "$app\story.jar" --main-class story.Main -C $classes .
    if ($LASTEXITCODE) { throw 'JAR creation failed' }
    & "$jdk\bin\jlink.exe" --add-modules java.base --strip-debug --no-header-files --no-man-pages --output "$app\runtime"
    if ($LASTEXITCODE) { throw 'Runtime creation failed' }
    Copy-Item "$PSScriptRoot\run.cmd" $app
    Add-Type -AssemblyName System.IO.Compression.FileSystem
    [IO.Compression.ZipFile]::CreateFromDirectory($app, "$stage\portable.zip", [IO.Compression.CompressionLevel]::Optimal, $true)
    Copy-Item "$stage\portable.zip" $zip -Force
    Write-Host "Created $zip"
} finally {
    for ($attempt = 1; $attempt -le 5; $attempt++) {
        try {
            Remove-Item -LiteralPath $stage -Recurse -Force
            break
        } catch [IO.IOException] {
            if ($attempt -eq 5) { throw }
            Start-Sleep -Milliseconds 500
        }
    }
}
