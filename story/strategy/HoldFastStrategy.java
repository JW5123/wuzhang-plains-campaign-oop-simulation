package story.strategy;

import story.campaign.Battlefield;

public class HoldFastStrategy implements Strategy {
    private int trenchDepth;
    public void execute(Battlefield b) {
        trenchDepth = 1;
        System.out.println("魏軍堅壁不出，深溝高壘。司馬懿在帳中品茶，打算耗盡蜀糧。");
    }
}
