package story;

import story.army.Army;
import story.army.Troop;
import story.campaign.Battlefield;
import story.campaign.Campaign;
import story.campaign.Report;
import story.character.GuoHuai;
import story.character.JiangWei;
import story.character.SimaYi;
import story.character.ZhugeLiang;
import story.order.AssaultStep;
import story.order.ProvokeStep;
import story.order.StrategicOrder;
import story.order.SupplyTransportStep;
import story.strategy.BrocadePouch;
import story.strategy.EmptyCityStrategy;
import story.strategy.FireTrapStrategy;
import story.strategy.TauntStrategy;

import java.io.BufferedReader;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

import static java.lang.System.out;

public final class Main {
    private final BufferedReader input = new BufferedReader(new InputStreamReader(System.in));
    private final Battlefield field = new Battlefield("五丈原", "渭水南岸高地");
    private final ZhugeLiang zhuge = new ZhugeLiang(field.getSituation());
    private final SimaYi sima = new SimaYi(field);
    private final Army shu = new Army("北伐軍",
            new Army("分軍甲", new Troop("甲一", 100, 100), new Troop("甲二", 100, 100)),
            new Army("分軍乙", new Troop("乙一", 100, 100), new Troop("乙二", 100, 100)));
    private final Army wei = new Army("魏軍", new Troop("主力甲", 100, 100),
            new Troop("主力乙", 90, 90), new Troop("餘部", 120, 110));
    private final JiangWei jiang = new JiangWei(zhuge, shu, field);
    private final GuoHuai guo = new GuoHuai(wei);
    private final Campaign campaign = new Campaign(field, zhuge, sima);
    private final SupplyTransportStep supply = new SupplyTransportStep();
    private final AssaultStep assault = new AssaultStep(jiang, wei);
    private final StrategicOrder order = new StrategicOrder(supply, new ProvokeStep(sima), assault);

    public static void main(String[] args) throws IOException {
        try {
            new Main().play();
        } catch (EOFException e) {
            out.println("已離開戰役，本次進度不儲存。");
        }
    }

    private void play() throws IOException {
        sima.enlist(guo);
        campaign.start();
        out.println("輪流指揮故事中的人物。輸入選項編號後按 Enter。數值為模擬單位。");
        out.println("隨時輸入 S 查戰況、P 查封條、Q 離開。");
        campaign.addOrder(order);
        chapter("一　北伐破局令");
        out.println("諸葛亮擬定凶險萬分的破局令。依序運糧、挑釁，待魏軍露出破綻後強攻。");
        decide("諸葛亮｜軍令交給誰？", 1, "郭淮隸屬魏軍，不能接受蜀軍軍令。", "郭淮", "姜維");
        zhuge.assignOrder(order, jiang);
        distribute();
        chapter("二　渭水截糧");
        transport();
        chapter("三　魏營掛衣");
        decide("姜維｜下一道任務", 0, "魏軍壁壘森嚴，強攻時機未到。", "送巾幗女裝", "強攻魏營");
        jiang.executeOrder(order);
        pressureCamp();
        out.println("前兩項紀錄保留，姜維仍統領北伐軍，留守前營。");

        chapter("四　夜半兵臨");
        decide("司馬懿｜耐性已盡，決定放棄堅守", 1, "司馬懿已按捺不住，決定趁夜渡河。",
                "堅壁不出", "夜襲蜀營");
        sima.formulateStrategy().execute(field);
        usePouch();

        chapter("五　上方谷");
        out.println("數日後，諸葛亮提醒姜維留意上方谷。谷中屯有炊事用柴薪，魏軍正在附近活動。");
        decide("姜維｜天氣晴朗，魏軍尚在谷外", 0, "魏軍尚未入谷，沒有符合條件的錦囊。",
                "佯退誘敵入谷", "立即拆囊");
        field.getSituation().lure();
        out.println("魏軍追入上方谷，天氣由晴朗轉為乾燥強風。");
        field.changeWeather("乾燥強風");
        usePouch();
        assault.allowAttack();

        chapter("六　重授軍令");
        decide("諸葛亮｜如何把握戰機？", 1, "軍令尚未指派，姜維無權執行。", "直接執行軍令", "重新指派姜維");
        zhuge.assignOrder(order, jiang);
        out.println(order);
        decide("姜維｜從哪一項接續？", 2, "已完成的環節不必重做。", "運糧", "挑釁", "強攻");
        jiang.executeOrder(order);
        sima.rage();

        chapter("七　最後一封信");
        Report report = new Report("蜀軍軍情", "司馬懿接連受挫，已怒而失其理智。", 1);
        decide(report.toString(), 0, "尚須處理最後一份軍情。", "核對軍情與封條", "立即結案");
        if (zhuge.analyzeIntel(report)) field.getSituation().reportDefeats(sima);
        usePouch();
        decide("諸葛亮｜核對三項完成紀錄後處置軍令", 1, "戰事已定，軍令應收入卷宗。",
                "撤銷指派", "封存結案");
        campaign.end();
    }

    // 書信可逐封寄出，也可連續寄出。軍令進度由步驟物件保存。
    private void pressureCamp() throws IOException {
        while (order.assignedTo(jiang)) {
            int action = choose("諸葛亮｜魏營壁壘森嚴，司馬懿耐性 " + sima.getPatience(),
                    "撤銷指派", "寄一封譏諷信", "接連寄信至耐性耗盡", "命姜維強攻");
            switch (action) {
                case 0 -> {
                    if (sima.getPatience() > 0) out.println("司馬懿仍沉得住氣，先以書信消磨耐性。");
                    else {
                        zhuge.revokeOrder(order);
                        out.println("諸葛亮撤銷指派。");
                    }
                }
                case 1, 2 -> {
                    if (sima.getPatience() == 0) out.println("耐性已盡，魏營仍無破綻。請處置軍令。");
                    int count = action == 1 ? Math.min(1, sima.getPatience()) : sima.getPatience();
                    for (int i = 0; i < count; i++) {
                        zhuge.sendTauntLetter(sima);
                        if (sima.getPatience() == 2) out.println("司馬懿一笑置之。");
                    }
                }
                case 3 -> {
                    jiang.executeOrder(order);
                    out.println("魏軍尚無破綻，諸葛亮不准出擊。強攻仍未完成。");
                }
            }
        }
    }

    private void distribute() throws IOException {
        List<BrocadePouch> sealed = new ArrayList<>(List.of(
                zhuge.preparePouch("敵軍逼近營門，援軍未至方可拆", new EmptyCityStrategy(sima)),
                zhuge.preparePouch("敵軍入谷，天乾風急", new FireTrapStrategy(wei)),
                zhuge.preparePouch("敵將接連受挫，怒而失其理智", new TauntStrategy(sima))));
        while (!sealed.isEmpty()) {
            int i = choose("諸葛亮｜選擇交給姜維的錦囊，須交齊三只", sealed.stream().map(Object::toString).toArray(String[]::new));
            zhuge.handOverPouch(sealed.remove(i), jiang);
        }
    }

    private void transport() throws IOException {
        decide("姜維｜選擇首項任務", 0, "須先運糧，才能挑釁。", "派出木牛流馬", "送女裝");
        jiang.executeOrder(order);
        Report report = new Report("魏軍斥候", "蜀軍正以木牛流馬運糧。", 1);
        decide("司馬懿｜" + report, 1, "主力仍須留守，先研判斥候報告。", "全軍渡河", "查核軍情");
        if (!sima.analyzeIntel(report)) throw new IllegalStateException("情報不可信");
        out.println("情報可信。司馬懿只派郭淮率少數部隊渡河。");
        guo.interceptSupply(supply.cart(selectCart("郭淮｜選擇截獲哪一車")));
        while (!supply.reroute(selectCart("姜維｜選擇蜀軍糧車增載後方糧草，改道補給"))) {
            out.println("該車已改隸魏軍，請重新調度。");
        }
        jiang.executeOrder(order);
    }

    private int selectCart(String title) throws IOException {
        return choose(title, supply.cart(0).toString(), supply.cart(1).toString(), supply.cart(2).toString());
    }

    private void usePouch() throws IOException {
        List<BrocadePouch> pouches = jiang.carried();
        while (true) {
            int index = choose("姜維｜依封條選擇錦囊（依交付順序排列）",
                    pouches.stream().map(Object::toString).toArray(String[]::new));
            BrocadePouch p = pouches.get(index);
            if (p.isTriggered(field.getSituation())) {
                jiang.openPouch(p);
                return;
            }
            out.println("該錦囊已拆或條件未成立，請核對封條。");
        }
    }

    private void chapter(String title) {
        out.println("\n━━ " + title + " ━━");
        out.println(order);
    }

    private void decide(String title, int correct, String reason, String... options) throws IOException {
        while (choose(title, options) != correct) out.println(reason);
    }

    private int choose(String title, String... options) throws IOException {
        while (true) {
            out.println("\n" + title);
            for (int i = 0; i < options.length; i++) out.println("  " + (i + 1) + "  " + options[i]);
            out.print("[S 戰況 / P 封條 / Q 離開] > ");
            out.flush();
            String line = input.readLine();
            if (line == null) throw new EOFException();
            switch (line.strip().toUpperCase(java.util.Locale.ROOT)) {
                case "Q" -> throw new EOFException();
                case "S" -> {
                    out.println(field);
                    out.println(order);
                    sima.act();
                    jiang.act();
                    guo.act();
                    supply.inspect();
                }
                case "P" -> {
                    out.println("姜維攜帶 " + jiang.carried().size() + " 只錦囊");
                    jiang.carried().forEach(out::println);
                }
                default -> {
                    for (int i = 0; i < options.length; i++)
                        if (line.strip().equals(String.valueOf(i + 1))) return i;
                    out.println("請輸入畫面上的編號或 S、P、Q。");
                }
            }
        }
    }
}

