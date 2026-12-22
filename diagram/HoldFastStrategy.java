package diagram;

public class HoldFastStrategy implements Strategy {
    private int trenchDepth;
    public void execute(Battlefield b) {
        throw new UnsupportedOperationException("僅示範 UML 結構");
    }
}
