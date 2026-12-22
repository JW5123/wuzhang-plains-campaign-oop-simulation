package story.character;

import story.campaign.BattleSituation;
import story.strategy.BrocadePouch;
import story.strategy.Strategy;

public class ZhugeLiang extends Commander {
    private String title;
    public BrocadePouch preparePouch(String condition, Strategy s) {
        return new BrocadePouch(++serial, condition, s, situation);
    }
    public void handOverPouch(BrocadePouch p, JiangWei to) {
        to.receive(this, p);
    }
    public void sendTauntLetter(Commander target) {
        target.losePatience(1);
        System.out.println("諸葛亮又寄去一封譏諷信。" + target.name + "剩餘耐性 " + target.patience);
    }

    private int serial;
    private final BattleSituation situation;

    public ZhugeLiang(BattleSituation situation) {
        super("諸葛亮", Faction.SHU);
        title = "蜀漢丞相";
        this.situation = situation;
    }
}
