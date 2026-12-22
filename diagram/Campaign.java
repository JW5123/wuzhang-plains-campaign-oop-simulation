package diagram;

import java.util.List;

public class Campaign {
    private String campaignName;
    private int expeditionNo;
    private int startYear;
    private List<StrategicOrder> orders;
    private Battlefield battlefield;
    private List<Commander> participants;
    public void start() {
        throw new UnsupportedOperationException("僅示範 UML 結構");
    }
    public void addOrder(StrategicOrder o) {
        throw new UnsupportedOperationException("僅示範 UML 結構");
    }
    public void end() {
        throw new UnsupportedOperationException("僅示範 UML 結構");
    }
}
