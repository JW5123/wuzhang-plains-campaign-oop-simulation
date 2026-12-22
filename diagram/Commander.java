package diagram;

import java.util.List;

public class Commander extends Character {
    protected int wisdom;
    protected int patience;
    protected boolean enraged;
    protected Strategy currentStrategy;
    private int commandLevel;
    private List<Character> subordinates;
    public Strategy formulateStrategy() {
        throw new UnsupportedOperationException("僅示範 UML 結構");
    }
    public boolean analyzeIntel(Report r) {
        throw new UnsupportedOperationException("僅示範 UML 結構");
    }
    public void losePatience(int v) {
        throw new UnsupportedOperationException("僅示範 UML 結構");
    }
    public void assignOrder(StrategicOrder o, Character c) {
        throw new UnsupportedOperationException("僅示範 UML 結構");
    }
    public void revokeOrder(StrategicOrder o) {
        throw new UnsupportedOperationException("僅示範 UML 結構");
    }
    public void deployArmy(Army a, Battlefield b) {
        throw new UnsupportedOperationException("僅示範 UML 結構");
    }
}
