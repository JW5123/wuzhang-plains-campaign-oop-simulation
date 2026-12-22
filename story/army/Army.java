package story.army;

import java.util.ArrayList;
import java.util.List;

public class Army extends Unit {
    private List<Unit> units = new ArrayList<>();
    public int getStrength() {
        return units.stream().mapToInt(Unit::getStrength).sum();
    }
    public void receiveAttack(int power) {
        for (Unit u : List.copyOf(units)) {
            u.receiveAttack(power);
            if (u.getStrength() == 0) {
                removeUnit(u);
                System.out.println(u.unitName + " 潰散，移出編制。");
            }
        }
    }
    public void addUnit(Unit u) {
        if (u == this || units.contains(u) || u instanceof Army a && a.contains(this))
            throw new IllegalArgumentException("重複或循環編制");
        units.add(u);
    }
    public void removeUnit(Unit u) {
        units.remove(u);
    }

    public Army(String name, Unit... members) {
        unitName = name;
        for (Unit u : members) addUnit(u);
    }

    private boolean contains(Unit target) {
        return units.stream().anyMatch(u -> u == target || u instanceof Army a && a.contains(target));
    }

    public void inspect(String indent) {
        System.out.println(indent + unitName + " 戰力 " + getStrength());
        for (Unit u : units) {
            if (u instanceof Army a) a.inspect(indent + "  ");
            else System.out.println(indent + "  " + u.unitName + " 戰力 " + u.getStrength());
        }
    }
}
