package story.strategy;

import story.army.Army;
import story.campaign.Battlefield;

public class FireTrapStrategy implements Strategy {
    private int fuelAmount;
    public void execute(Battlefield b) {
        System.out.println("【火攻上方谷】炊事用的柴薪化為烈焰。司馬懿仰天盼雨，天卻未落半滴雨。");
        target.receiveAttack(fuelAmount);
        System.out.println("魏軍陣腳大亂，諸葛亮判斷強攻時機已到。");
    }

    private final Army target;
    public FireTrapStrategy(Army target) {
        this.target = target;
        fuelAmount = 40;
    }
}
