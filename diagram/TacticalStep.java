package diagram;

public abstract class TacticalStep {
    protected int stepNo;
    protected String description;
    protected boolean completed;
    public abstract void run();
}
