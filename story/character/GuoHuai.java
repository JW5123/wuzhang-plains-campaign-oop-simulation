package story.character;

import story.army.Army;
import story.order.WoodenOxCart;

public class GuoHuai extends General {
    private int interceptRange;
    public void interceptSupply(WoodenOxCart cart) {
        if (interceptRange > 0) cart.capture(faction);
    }

    public GuoHuai(Army army) {
        super("郭淮", Faction.WEI, army);
        interceptRange = 1;
    }
}
