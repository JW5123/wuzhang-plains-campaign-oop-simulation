package story.campaign;

import story.character.SimaYi;

public class BattleSituation {
    private boolean enemyNearCamp;
    private boolean reinforcementsArrived;
    private boolean enemyInValley;
    private String weather;
    private boolean enemyCommanderRepeatedlyDefeated;
    private boolean enemyCommanderLostReason;

    public void near(boolean value) { enemyNearCamp = value; }
    void weather(String value) { weather = value; }
    public void lure() { enemyInValley = true; }
    public void reportDefeats(SimaYi sima) {
        enemyCommanderRepeatedlyDefeated = true;
        enemyCommanderLostReason = sima.isEnraged();
    }

    public boolean matches(String condition) {
        return switch (condition) {
            case "敵軍逼近營門，援軍未至方可拆" -> enemyNearCamp && !reinforcementsArrived;
            case "敵軍入谷，天乾風急" -> enemyInValley && "乾燥強風".equals(weather);
            case "敵將接連受挫，怒而失其理智" -> enemyCommanderRepeatedlyDefeated && enemyCommanderLostReason;
            default -> false;
        };
    }
}
