package story.order;

import story.army.Army;
import story.character.JiangWei;

public class AssaultStep extends TacticalStep {
    private int assaultPower;
    public void run() {
        if (completed || !opening) return;
        int before = target.getStrength();
        general.leadAssault(target);
        assaultPower = before - target.getStrength();
        completed = assaultPower > 0;
        System.out.println("魏軍損失戰力 " + assaultPower + "，主力被擊退。");
    }

    private boolean opening;
    private final JiangWei general;
    private final Army target;

    public AssaultStep(JiangWei general, Army target) {
        super(3, "強攻");
        this.general = general;
        this.target = target;
    }

    public void allowAttack() { opening = true; }
}
