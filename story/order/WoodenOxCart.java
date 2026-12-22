package story.order;

import story.character.Faction;

public class WoodenOxCart {
    private String cartId;
    private int loadCapacity;
    private Faction owner;
    public void load(int grain) {
        if (grain < 0 || grain > loadCapacity || owner != Faction.SHU) throw new IllegalArgumentException();
        cargo = grain;
    }
    public void transport() {
        if (cargo == 0 || owner != Faction.SHU) throw new IllegalStateException();
        traveling = true;
        System.out.println(cartId + " 載糧出發。");
    }
    public void capture(Faction by) {
        if (!traveling) throw new IllegalStateException();
        owner = by;
        traveling = false;
        System.out.println("郭淮率少數部隊渡河，截獲" + cartId + "與車上糧草。魏軍主力仍堅守。");
    }

    private int cargo;
    private boolean traveling;

    public WoodenOxCart(String id, int capacity) {
        cartId = id;
        loadCapacity = capacity;
        owner = Faction.SHU;
    }

    boolean available() { return owner == Faction.SHU; }

    void replenish(int amount) { load(cargo + amount); }

    int unload() {
        if (!traveling) return 0;
        traveling = false;
        int amount = cargo;
        cargo = 0;
        return amount;
    }

    public String toString() {
        return cartId + "〔" + (available() ? "蜀" : "魏") + "〕載糧 " + cargo + "/" + loadCapacity;
    }
}
