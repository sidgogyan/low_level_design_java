package factories;

import strategy.SlotAssignStrategy.NearestSlotAssignStrategy;
import strategy.SlotAssignStrategy.RandomSlotAssignStrategy;
import strategy.SlotAssignStrategy.SlotAssignStrategy;

public class SlotAssignStrategyFactory {

    public static SlotAssignStrategy getSlotAssignStrategy(String strategy){
        if(strategy.equals("random")){
            return new RandomSlotAssignStrategy();
        }
        else{
            return new NearestSlotAssignStrategy();
        }

    }
}
