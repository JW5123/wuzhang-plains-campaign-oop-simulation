package story.character;

import story.army.Army;
import story.campaign.Battlefield;
import story.order.StrategicOrder;

public class General extends Character {
    protected int martialPower;
    private Army army;
    public void executeOrder(StrategicOrder o) {
        if (!o.assignedTo(this)) throw new IllegalStateException("未領此令");
        o.execute();
    }
    public void marchTo(Battlefield b) {
        System.out.println(name + " 率軍前往" + b.location() + "。");
    }
    public void attack(Army target) {
        target.receiveAttack(Math.min(army.getStrength(), martialPower));
    }

    public General(String name, Faction faction, Army army) {
        super(name, faction);
        this.army = army;
        martialPower = 60;
    }

    public void act() {
        army.inspect("  ");
    }
}
