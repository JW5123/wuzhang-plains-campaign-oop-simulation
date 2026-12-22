package story.campaign;

public class Battlefield {
    private String locationName;
    private String terrain;
    private String weather;
    public void changeWeather(String w) {
        weather = w;
        situation.weather(w);
    }

    private final BattleSituation situation = new BattleSituation();

    public Battlefield(String name, String terrain) {
        locationName = name;
        this.terrain = terrain;
        changeWeather("晴朗");
    }

    public String location() {
        return locationName;
    }

    public String toString() {
        return locationName + "｜" + terrain + "｜" + weather;
    }

    public BattleSituation getSituation() { return situation; }
}
