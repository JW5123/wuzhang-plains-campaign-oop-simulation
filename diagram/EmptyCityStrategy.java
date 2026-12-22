package diagram;

public class EmptyCityStrategy implements Strategy {
    private int decoyTroops;
    public void execute(Battlefield b) {
        throw new UnsupportedOperationException("僅示範 UML 結構");
    }
}
