package story.campaign;

import story.character.Commander;
import story.character.SimaYi;
import story.character.ZhugeLiang;
import story.order.OrderState;
import story.order.StrategicOrder;

import java.util.ArrayList;
import java.util.List;

public class Campaign {
    private String campaignName;
    private int expeditionNo;
    private int startYear;
    private List<StrategicOrder> orders = new ArrayList<>();
    private Battlefield battlefield;
    private List<Commander> participants;
    public void start() {
        System.out.println("《" + campaignName + "》　建興" + startYear + "年 · 第" + expeditionNo + "次北伐");
        System.out.println(battlefield + "　蜀軍在渭水南岸，魏軍在北岸築寨。");
        System.out.println("諸葛亮雖積勞成疾，仍為先帝遺志北伐。姜維統領北伐軍，郭淮擅長截糧。");
        participants.get(1).formulateStrategy().execute(battlefield);
    }
    public void addOrder(StrategicOrder o) {
        orders.add(o);
    }
    public void end() {
        if (participants.get(1).isAlive() || orders.isEmpty()
                || !orders.stream().allMatch(StrategicOrder::isFinished))
            throw new IllegalStateException("戰役尚未結束");
        for (StrategicOrder o : orders) o.changeState(OrderState.ARCHIVED);
        System.out.println("魏軍殘部撤退。諸葛亮將軍令收入五丈原之戰卷宗。");
        orders.forEach(System.out::println);
        System.out.println("蜀軍大獲全勝。民間從此傳誦：「生孔明，氣死活仲達。」");
        System.out.println("據說那件巾幗女裝被魏營小兵偷偷收藏，成了鎮營之寶。");
    }

    public Campaign(Battlefield b, ZhugeLiang zhuge, SimaYi sima) {
        campaignName = "決戰五丈原 · 生孔明氣死活仲達";
        startYear = 12; // 建興紀年
        expeditionNo = 5;
        battlefield = b;
        participants = List.of(zhuge, sima);
    }
}
