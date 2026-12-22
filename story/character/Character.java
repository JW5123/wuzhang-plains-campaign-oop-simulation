package story.character;

public abstract class Character {
    protected String id;
    protected String name;
    protected int healthPoints;
    protected int loyalty;
    protected Faction faction;
    public abstract void act();
    public void takeDamage(int amount) {
        healthPoints = Math.max(0, healthPoints - Math.max(0, amount));
    }
    public boolean isAlive() {
        return healthPoints > 0;
    }

    protected Character(String name, Faction faction) {
        this.name = name;
        this.faction = faction;
        id = faction + "-" + name;
        loyalty = 100;
        healthPoints = 100;
    }

    public String getName() { return name; }
    public int getHealthPoints() { return healthPoints; }
}
