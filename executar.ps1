# Executa o sistema com o driver MySQL no classpath e console em UTF-8.
$ErrorActionPreference = 'Stop'

$raiz = Split-Path -Parent $MyInvocation.MyCommand.Path
Set-Location $raiz

$jar = Join-Path $raiz 'src/lib/mysql-connector-j-8.4.0.jar'
if (-not (Test-Path $jar)) {
    throw "Driver MySQL nao encontrado em $jar."
}

if (-not (Test-Path (Join-Path $raiz 'bin/view/Main.class'))) {
    & (Join-Path $raiz 'compilar.ps1')
}

$codificacaoSaidaAnterior = [Console]::OutputEncoding
try {
    try { [Console]::OutputEncoding = [System.Text.UTF8Encoding]::new() } catch { }
    java '-Dfile.encoding=UTF-8' '-Dstdout.encoding=UTF-8' '-Dstderr.encoding=UTF-8' -cp "bin;src/lib/mysql-connector-j-8.4.0.jar" view.Main
} finally {
    try { [Console]::OutputEncoding = $codificacaoSaidaAnterior } catch { }
}

exit $LASTEXITCODE
