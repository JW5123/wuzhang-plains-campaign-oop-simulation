# wuzhang-plains-campaign-oop-simulation

高等軟體工程專案。依據提供的改編故事及 UML 類別圖實作。

## Windows x64 可攜版（免安裝 Java）

將 `dist/Wuzhang-Windows-x64.zip` 複製到目標電腦，選擇「全部解壓縮」，開啟 `Wuzhang` 資料夾並雙擊 `run.cmd`。可離線執行。搬移時請保留同一資料夾中的 `story.jar`、`run.cmd` 和整個 `runtime` 目錄。

## 執行及打包

開發端需要 Windows x64 JDK 21。將 `JAVA_HOME` 設為 JDK 目錄後，在專案根目錄執行下列 PowerShell 指令。

```powershell
.\run.cmd        # 編譯 diagram 和 story，啟動 story.Main
.\package.ps1    # 重新編譯 story 並產生 dist/Wuzhang-Windows-x64.zip
```

## 操作

每回合先確認畫面上的角色，輸入選項編號並按 Enter。隨時可輸入 S 查看軍令、兩軍編制與戰力、司馬懿狀態、糧車歸屬，輸入 P 查看姜維持有的封條，輸入 Q 離開。進度只留在本次執行中。

* 諸葛亮可自行決定錦囊交付順序。之後選單依攜帶順序排列，請看封條文字與選單左側的編號。
* 以郭淮身分選定截獲的糧車後，換成姜維時就不能再用該車。另選一輛蜀車增載糧草，改道補給。
* 寄信可逐封操作或連續寄出。耐性耗盡時，仍須處理原有軍令。撤令只解除指派，姜維仍然統軍。
* 依故事條件拆囊。錯誤操作會說明原因，保留進度。主要事件及結局固定，不增加架空戰役或分歧結局。

## 兩版對照

diagram 內有圖中的 29 個型別，只有欄位、關聯、繼承與方法簽章。抽象方法及介面只做宣告，其餘方法拋出 UnsupportedOperationException，沒有 main。UML 以線表示的參戰者、戰場及糧車關聯也以欄位呈現。

story 內有相同的 29 個型別，另加終端機入口 Main。為了初始化物件、查詢狀態和連接各段情節，補上建構子、必要的參照和輔助方法。Main 負責輸入、情節順序與時機限制，領令、執行步驟、戰力計算、糧車易主及拆囊由各物件負責。

| 資料夾 | 分工 | 類別與型別 |
| --- | --- | --- |
| `story/` | 終端機入口與情節流程 | Main |
| `story/character/` | 人物與陣營 | Character、Commander、ZhugeLiang、SimaYi、General、JiangWei、GuoHuai、Faction |
| `story/army/` | 軍隊組合 | Unit、Army、Troop |
| `story/campaign/` | 戰役、環境與軍情 | Campaign、Battlefield、BattleSituation、Report |
| `story/order/` | 軍令及步驟 | StrategicOrder、OrderState、TacticalStep、SupplyTransportStep、ProvokeStep、AssaultStep、WoodenOxCart |
| `story/strategy/` | 錦囊及策略 | BrocadePouch、Strategy、HoldFastStrategy、NightRaidStrategy、EmptyCityStrategy、FireTrapStrategy、TauntStrategy |