$ErrorActionPreference = 'Stop'

$root = Split-Path -Parent $MyInvocation.MyCommand.Path
$core = Join-Path $root 'template-core'
$web = Join-Path $root 'template-web'
$environmentNames = @(
    'JAVA_HOME',
    'PATH',
    'SERVER_PORT',
    'SPRING_CLOUD_CONFIG_ENABLED',
    'SPRING_DATASOURCE_PASSWORD',
    'SPRING_DATASOURCE_URL',
    'SPRING_DATASOURCE_USERNAME',
    'SPRING_PROFILES_ACTIVE'
)
$previousEnvironment = @{}
foreach ($name in $environmentNames) {
    $previousEnvironment[$name] = [Environment]::GetEnvironmentVariable($name, 'Process')
}

$exitCode = 0
try {
    $javaCandidates = @()
    if (-not [string]::IsNullOrWhiteSpace($env:JAVA_HOME)) {
        $javaCandidates += $env:JAVA_HOME
    }
    $javaRoot = Join-Path $env:ProgramFiles 'Java'
    $javaCandidates += Get-ChildItem -Path $javaRoot -Directory -Filter 'jdk-17*' -ErrorAction SilentlyContinue |
        ForEach-Object { $_.FullName }

    $jdkHome = $null
    foreach ($candidate in $javaCandidates) {
        $releaseFile = Join-Path $candidate 'release'
        if (Test-Path $releaseFile) {
            $version = Get-Content $releaseFile |
                Where-Object { $_ -match '^JAVA_VERSION="17\.' } |
                Select-Object -First 1
            if ($version) {
                $jdkHome = $candidate
                break
            }
        }
    }
    if (-not $jdkHome) {
        throw 'JDK 17 was not found. Install JDK 17 or set JAVA_HOME to a JDK 17 installation.'
    }
    $env:JAVA_HOME = $jdkHome
    $java = Join-Path $env:JAVA_HOME 'bin\java.exe'

    if (-not (Test-Path (Join-Path $core 'mvnw.cmd'))) {
        throw "Maven wrapper not found in $core."
    }
    if (-not (Test-Path (Join-Path $web 'index.html'))) {
        throw "Web index not found in $web."
    }

    $env:PATH = "$($env:JAVA_HOME)\bin;$env:PATH"
    $env:SERVER_PORT = '9012'
    $env:SPRING_CLOUD_CONFIG_ENABLED = 'false'
    $env:SPRING_DATASOURCE_URL = 'jdbc:sqlserver://10.12.12.10\sql2022;databaseName=COMPTATIZ'
    $env:SPRING_PROFILES_ACTIVE = 'dev'
    $webPath = (Resolve-Path $web).Path.Replace('\', '/').TrimEnd('/')
    $webLocation = ([Uri]("file:///$webPath/")).AbsoluteUri

    if ([string]::IsNullOrWhiteSpace($env:SPRING_DATASOURCE_USERNAME)) {
        $env:SPRING_DATASOURCE_USERNAME = Read-Host 'SQL Server username'
    }
    if ([string]::IsNullOrWhiteSpace($env:SPRING_DATASOURCE_USERNAME)) {
        throw 'A SQL Server username is required.'
    }

    if ([string]::IsNullOrEmpty($env:SPRING_DATASOURCE_PASSWORD)) {
        $securePassword = Read-Host 'SQL Server password' -AsSecureString
        $passwordPointer = [Runtime.InteropServices.Marshal]::SecureStringToBSTR($securePassword)
        try {
            $env:SPRING_DATASOURCE_PASSWORD =
                [Runtime.InteropServices.Marshal]::PtrToStringBSTR($passwordPointer)
        }
        finally {
            [Runtime.InteropServices.Marshal]::ZeroFreeBSTR($passwordPointer)
            $securePassword.Dispose()
        }
    }
    if ([string]::IsNullOrEmpty($env:SPRING_DATASOURCE_PASSWORD)) {
        throw 'A SQL Server password is required.'
    }

    Write-Host 'Building the backend. Stop it with Ctrl+C after startup.'
    Write-Host 'Open http://localhost:9012/template-core/index.html in your browser.'
    Push-Location $core
    try {
        & .\mvnw.cmd '-DskipTests' 'package'
        if ($LASTEXITCODE -ne 0) {
            throw "Maven exited with code $LASTEXITCODE."
        }

        & $java '-jar' '.\target\template-core-0.0.1-SNAPSHOT.jar' "--spring.web.resources.static-locations=$webLocation"
        if ($LASTEXITCODE -ne 0) {
            throw "Application exited with code $LASTEXITCODE."
        }
    }
    finally {
        Pop-Location
    }
}
catch {
    Write-Host "ERROR: $_" -ForegroundColor Red
    $exitCode = 1
}
finally {
    foreach ($name in $environmentNames) {
        [Environment]::SetEnvironmentVariable($name, $previousEnvironment[$name], 'Process')
    }
}

exit $exitCode
