package story.character;

import story.army.Army;
import story.campaign.Battlefield;
import story.campaign.Report;
import story.order.OrderState;
import story.order.StrategicOrder;
import story.strategy.Strategy;

import java.util.ArrayList;
import java.util.List;

public class Commander extends Character {
    protected int wisdom;
    protected int patience;
    protected boolean enraged;
    protected Strategy currentStrategy;
    private int commandLevel;
    private List<Character> subordinates = new ArrayList<>();
    public Strategy formulateStrategy() {
        return currentStrategy;
    }
    public boolean analyzeIntel(Report r) {
        return r.isReliable();
    }
    public void losePatience(int v) {
        patience = Math.max(0, patience - v);
    }
    public void assignOrder(StrategicOrder o, Character c) {
        if (!subordinates.contains(c)) throw new IllegalArgumentException();
        o.assign(c);
    }
    public void revokeOrder(StrategicOrder o) {
        if (subordinates.stream().noneMatch(o::assignedTo)) throw new IllegalStateException();
        o.changeState(OrderState.UNASSIGNED);
    }
    public void deployArmy(Army a, Battlefield b) {
        System.out.println(name + "部署" + a.getUnitName() + "於" + b.location() + "。");
    }

    public Commander(String name, Faction faction) {
        super(name, faction);
        wisdom = commandLevel = 100;
        patience = 3;
    }

    public void enlist(Character c) {
        if (c.faction != faction) throw new IllegalArgumentException();
        subordinates.add(c);
    }

    public void act() {
        System.out.println(name + "　體力 " + healthPoints + "　耐性 " + patience);
    }

    public int getPatience() { return patience; }
    public boolean isEnraged() { return enraged; }
}
