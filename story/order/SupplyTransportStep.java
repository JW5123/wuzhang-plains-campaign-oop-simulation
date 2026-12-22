package story.order;

import java.util.List;

public class SupplyTransportStep extends TacticalStep {
    private int grainAmount;
    private List<WoodenOxCart> carts;
    public void run() {
        if (completed) return;
        if (!departed) {
            for (WoodenOxCart cart : carts) {
                cart.load(grainAmount / carts.size());
                cart.transport();
            }
            departed = true;
            System.out.println("斥候已記錄蜀軍補給動向。糧未到前線，運糧仍未完成。");
        } else if (replacement != null) {
            replacement.replenish(grainAmount / carts.size());
            replacement.transport();
            int delivered = carts.stream().mapToInt(WoodenOxCart::unload).sum();
            completed = delivered == grainAmount;
            if (completed) System.out.println("姜維調度後方糧草，改走其他補給路線。數日後糧草全數送達。");
        }
    }

    private boolean departed;
    private WoodenOxCart replacement;

    public SupplyTransportStep() {
        super(1, "運糧");
        grainAmount = 3;
        carts = List.of(new WoodenOxCart("木牛流馬甲", 2),
                new WoodenOxCart("木牛流馬乙", 2), new WoodenOxCart("木牛流馬丙", 2));
    }

    public WoodenOxCart cart(int i) { return carts.get(i); }

    public boolean reroute(int index) {
        if (!cart(index).available()) return false;
        replacement = cart(index);
        return true;
    }

    public void inspect() { carts.forEach(System.out::println); }
}
