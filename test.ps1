$ErrorActionPreference = 'Stop'
Push-Location $PSScriptRoot
$original = [Console]::OutputEncoding
try {
    [Console]::OutputEncoding = [Text.UTF8Encoding]::new($false)
    & .\run.cmd build
    if ($LASTEXITCODE) { throw 'Build failed' }
    $java = 'C:\Java\jdk-21.0.3+9\bin\java.exe'
    if (!(Test-Path $java)) { $java = Join-Path $env:JAVA_HOME 'bin\java.exe' }
    function Invoke-StoryTest([string]$keys, [string[]]$expected) {
        $lines = $keys.Split(' ') | & $java '-Dstdout.encoding=UTF-8' -cp out story.Main
        if ($LASTEXITCODE) { throw 'Java error' }
        $result = $lines -join "`n"
        $index = 0
        foreach ($item in $expected) {
            $pos = $result.IndexOf($item, $index, [StringComparison]::Ordinal)
            if ($pos -lt 0) { throw "Missing or out of sequence: $item" }
            $index = $pos + $item.Length
        }
        Write-Host "PASS ($($expected.Count) checks)"
    }
    Invoke-StoryTest '2 1 1 1 1 2 2 1 1 2 2 2 1 2 1 1 2 2 3 1 3 2' @(
        '北伐破局令〔未指派〕', '北伐破局令〔執行中 · 姜維〕', '截獲木牛流馬乙',
        '數日後糧草全數送達', '司馬懿收下巾幗女裝',
        '北伐破局令〔未指派〕風險 5  1.運糧✓  2.挑釁✓  3.強攻…',
        '【空城計】', '悻悻退兵', '【火攻上方谷】', '北伐破局令〔執行中 · 姜維〕',
        '主力甲 潰散', '司馬懿怒火攻心', '仲達，汝且氣乎？', '當場氣絕',
        '北伐破局令〔已封存〕風險 5  1.運糧✓  2.挑釁✓  3.強攻✓', '鎮營之寶')
    Invoke-StoryTest 'x S 1 2 3 2 1 P 2 1 1 2 3 S 3 2 2 1 4 1 3 1 1 2 1 3 2 1 3 2 1 2 1 3 2 1 2 1 1 2' @(
        '請輸入畫面上的編號', '北伐軍 戰力', '姜維攜帶 3 只錦囊', '木牛流馬丙〔魏〕',
        '該車已改隸魏軍', '強攻仍未完成', '條件未成立', '【空城計】',
        '【火攻上方谷】', '【嘲諷計】', '已封存', '蜀軍大獲全勝')
    Invoke-StoryTest 'q' @('已離開戰役')
} finally {
    [Console]::OutputEncoding = $original
    Pop-Location
}
