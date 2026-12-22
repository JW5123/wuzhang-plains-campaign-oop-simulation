package diagram;

public abstract class Character {
    protected String id;
    protected String name;
    protected int healthPoints;
    protected int loyalty;
    protected Faction faction;
    public void act() {
        throw new UnsupportedOperationException("僅示範 UML 結構");
    }
    public void takeDamage(int amount) {
        throw new UnsupportedOperationException("僅示範 UML 結構");
    }
    public boolean isAlive() {
        throw new UnsupportedOperationException("僅示範 UML 結構");
    }
}

