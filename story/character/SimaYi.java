package story.character;

import story.campaign.Battlefield;
import story.strategy.HoldFastStrategy;
import story.strategy.NightRaidStrategy;
import story.strategy.Strategy;

public class SimaYi extends Commander {
    private int suspicion;
    public void acceptGift(String item) {
        System.out.println("魏將破口大罵。司馬懿收下" + item + "，命人掛在帳外當旗幟。");
        System.out.println("「孔明遠道而來，竟還記得替老夫添置衣裳，實在有心！」");
    }
    public boolean doubt(int decoys) {
        return suspicion > decoys;
    }
    public void retreat() {
        System.out.println("司馬懿疑有伏兵，悻悻退兵。");
        field.getSituation().near(false);
    }

    private final Battlefield field;

    public SimaYi(Battlefield field) {
        super("司馬懿", Faction.WEI);
        this.field = field;
        suspicion = 10;
        currentStrategy = new HoldFastStrategy();
    }

    public Strategy formulateStrategy() {
        if (patience == 0) currentStrategy = new NightRaidStrategy();
        return currentStrategy;
    }

    public void rage() {
        enraged = true;
        takeDamage(90);
        System.out.println("司馬懿怒火攻心，連日咳血，失去理智。");
    }
}
