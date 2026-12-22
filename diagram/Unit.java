package diagram;

public abstract class Unit {
    protected String unitName;
    public abstract int getStrength();
    public abstract void receiveAttack(int power);
}
