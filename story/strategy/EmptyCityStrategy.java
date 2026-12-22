package story.strategy;

import story.campaign.Battlefield;
import story.character.SimaYi;

public class EmptyCityStrategy implements Strategy {
    private int decoyTroops;
    public void execute(Battlefield b) {
        System.out.println("【空城計】姜維命士兵隱蔽，大開營門，僅留少數人從容掃地。");
        if (sima.doubt(decoyTroops)) sima.retreat();
    }

    private final SimaYi sima;
    public EmptyCityStrategy(SimaYi sima) {
        this.sima = sima;
        decoyTroops = 3;
    }
}
