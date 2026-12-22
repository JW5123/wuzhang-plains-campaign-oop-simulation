package story.army;

public class Troop extends Unit {
    private int soldierCount;
    private int morale;
    public int getStrength() {
        return soldierCount * morale / 100;
    }
    public void receiveAttack(int power) {
        if (power <= 0) return;
        soldierCount = Math.max(0, soldierCount - power);
        morale = Math.max(0, morale - power);
    }

    public Troop(String name, int count, int morale) {
        unitName = name;
        soldierCount = count;
        this.morale = morale;
    }
}
