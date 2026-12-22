package diagram;

import java.util.List;

public class StrategicOrder {
    private String orderId;
    private int dangerRank;
    private OrderState state;
    private List<TacticalStep> steps;
    private Character assignee;
    public void changeState(OrderState s) {
        throw new UnsupportedOperationException("僅示範 UML 結構");
    }
    public void execute() {
        throw new UnsupportedOperationException("僅示範 UML 結構");
    }
    public boolean isFinished() {
        throw new UnsupportedOperationException("僅示範 UML 結構");
    }
}
