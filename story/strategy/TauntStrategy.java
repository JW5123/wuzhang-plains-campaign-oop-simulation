package story.strategy;

import story.campaign.Battlefield;
import story.character.SimaYi;

public class TauntStrategy implements Strategy {
    private String tauntText;
    public void execute(Battlefield b) {
        System.out.println("【嘲諷計】姜維遣人送信：「" + tauntText + "」");
        System.out.println("司馬懿雙手顫抖：「諸葛村夫！欺人太甚！」話音未落，當場氣絕。");
        sima.takeDamage(sima.getHealthPoints());
    }

    private final SimaYi sima;
    public TauntStrategy(SimaYi sima) {
        this.sima = sima;
        tauntText = "仲達，汝且氣乎？";
    }
}
