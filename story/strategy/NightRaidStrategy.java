package story.strategy;

import story.campaign.Battlefield;

public class NightRaidStrategy implements Strategy {
    private int raidTroops;
    public void execute(Battlefield b) {
        raidTroops = 1;
        b.getSituation().near(true);
        System.out.println("司馬懿改採夜襲！魏軍渡河逼近營門。諸葛亮在後方，援軍未至。");
    }
}
