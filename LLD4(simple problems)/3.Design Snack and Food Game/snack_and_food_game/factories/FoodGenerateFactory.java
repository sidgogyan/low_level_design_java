package factories;

import enums.FoodType;
import models.Food;

public class FoodGenerateFactory {

    public static Food getFood(FoodType foodType){

        switch (foodType) {
            case FoodType.BRONZE:
                return new Food(FoodType.BRONZE, 'B', 1);
            case FoodType.SILVER:
                return new Food(FoodType.SILVER, 'S', 5);
            case FoodType.GOLD:
                return new Food(FoodType.GOLD, 'G', 10);
            case FoodType.DIAMOND:
                return new Food(FoodType.DIAMOND, 'D', 25);
            default:
                throw new IllegalArgumentException("Unknown food type: " + foodType);
        }


    }
}
