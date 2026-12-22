package story.order;

public abstract class TacticalStep {
    protected int stepNo;
    protected String description;
    protected boolean completed;
    public abstract void run();

    protected TacticalStep(int no, String text) {
        stepNo = no;
        description = text;
    }

    public String toString() {
        return stepNo + "." + description + (completed ? "✓" : "…");
    }
}
