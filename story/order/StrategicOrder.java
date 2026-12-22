package story.order;

import story.character.Character;

import java.util.List;

public class StrategicOrder {
    private String orderId;
    private int dangerRank;
    private OrderState state = OrderState.UNASSIGNED;
    private List<TacticalStep> steps;
    private Character assignee;
    public void changeState(OrderState s) {
        boolean valid = switch (state) {
            case UNASSIGNED -> s == OrderState.IN_PROGRESS && assignee != null;
            case IN_PROGRESS -> s == OrderState.UNASSIGNED || s == OrderState.ARCHIVED && isFinished();
            case ARCHIVED -> false;
        };
        if (!valid) throw new IllegalStateException("軍令狀態不可如此轉換");
        state = s;
        if (s == OrderState.UNASSIGNED) assignee = null;
    }
    public void execute() {
        if (state != OrderState.IN_PROGRESS) throw new IllegalStateException("軍令未在執行中");
        steps.stream().filter(s -> !s.completed).findFirst().ifPresent(TacticalStep::run);
    }
    public boolean isFinished() {
        return steps.stream().allMatch(s -> s.completed);
    }

    public StrategicOrder(SupplyTransportStep supply, ProvokeStep provoke, AssaultStep assault) {
        orderId = "北伐破局令";
        dangerRank = 5;
        steps = List.of(supply, provoke, assault);
    }

    public void assign(Character c) {
        if (state != OrderState.UNASSIGNED) throw new IllegalStateException();
        assignee = c;
        changeState(OrderState.IN_PROGRESS);
    }

    public boolean assignedTo(Character c) {
        return state == OrderState.IN_PROGRESS && c == assignee;
    }

    public String toString() {
        String label = switch (state) {
            case UNASSIGNED -> "未指派";
            case IN_PROGRESS -> "執行中 · " + assignee.getName();
            case ARCHIVED -> "已封存";
        };
        String result = orderId + "〔" + label + "〕風險 " + dangerRank;
        for (TacticalStep step : steps) result += "  " + step;
        return result;
    }
}
