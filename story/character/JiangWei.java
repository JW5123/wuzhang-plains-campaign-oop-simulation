package story.character;

import story.army.Army;
import story.campaign.Battlefield;
import story.strategy.BrocadePouch;

import java.util.ArrayList;
import java.util.List;

public class JiangWei extends General {
    private ZhugeLiang mentor;
    private List<BrocadePouch> pouches = new ArrayList<>();
    public void leadAssault(Army target) {
        System.out.println("姜維率北伐軍全軍強攻！");
        attack(target);
    }
    public void openPouch(BrocadePouch p) {
        if (!pouches.contains(p)) throw new IllegalArgumentException("未攜帶此錦囊");
        p.open().execute(field);
    }

    private final Battlefield field;

    public JiangWei(ZhugeLiang mentor, Army army, Battlefield field) {
        super("姜維", Faction.SHU, army);
        this.mentor = mentor;
        this.field = field;
        mentor.enlist(this);
    }

    void receive(ZhugeLiang from, BrocadePouch pouch) {
        if (mentor != from) throw new IllegalArgumentException();
        pouches.add(pouch);
    }

    public List<BrocadePouch> carried() {
        return List.copyOf(pouches);
    }
}
