# Compila todos os fontes de src para bin, usando o driver MySQL do classpath.
$ErrorActionPreference = 'Stop'

$raiz = Split-Path -Parent $MyInvocation.MyCommand.Path
Set-Location $raiz

$jar = Join-Path $raiz 'src/lib/mysql-connector-j-8.4.0.jar'
if (-not (Test-Path $jar)) {
    throw "Driver MySQL nao encontrado em $jar."
}

Remove-Item -Recurse -Force (Join-Path $raiz 'bin') -ErrorAction SilentlyContinue
New-Item -ItemType Directory -Force (Join-Path $raiz 'bin') | Out-Null

$fontes = Get-ChildItem -Recurse -Filter *.java (Join-Path $raiz 'src') | ForEach-Object FullName
javac -encoding UTF-8 -cp $jar -d (Join-Path $raiz 'bin') $fontes
if ($LASTEXITCODE -ne 0) {
    throw 'Falha na compilacao.'
}

Write-Host 'Compilado com sucesso para a pasta bin.' -ForegroundColor Green
