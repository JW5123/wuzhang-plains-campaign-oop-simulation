package story.strategy;

import story.campaign.BattleSituation;

public class BrocadePouch {
    private String pouchId;
    private String triggerCondition;
    private boolean opened;
    private Strategy content;
    public boolean isTriggered(BattleSituation situation) {
        return !opened && situation.matches(triggerCondition);
    }
    public Strategy open() {
        if (!isTriggered(situation)) throw new IllegalStateException("封條條件未成立或已拆封");
        opened = true;
        return content;
    }

    private final BattleSituation situation;

    public BrocadePouch(int id, String condition, Strategy strategy, BattleSituation situation) {
        pouchId = "錦囊" + id;
        triggerCondition = condition;
        content = strategy;
        this.situation = situation;
    }

    public String toString() {
        return pouchId + (opened ? "〔已拆〕" : "〔密封〕") + triggerCondition;
    }
}
