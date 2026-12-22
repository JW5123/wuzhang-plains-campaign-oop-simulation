package story.order;

import story.character.SimaYi;

public class ProvokeStep extends TacticalStep {
    private String giftItem;
    private int provocationPower;
    public void run() {
        if (completed) return;
        target.acceptGift(giftItem);
        target.losePatience(provocationPower);
        completed = true;
        System.out.println("姜維確認女裝送達。司馬懿仍不出戰。");
    }

    private final SimaYi target;
    public ProvokeStep(SimaYi target) {
        super(2, "挑釁");
        this.target = target;
        giftItem = "巾幗女裝";
        provocationPower = 0; // 欣然收下，後續書信才消磨耐性
    }
}
