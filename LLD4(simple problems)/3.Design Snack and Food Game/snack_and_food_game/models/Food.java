package models;

import enums.FoodType;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Food {
    FoodType foodType;
    char symbol;
    int val;

    public Food(FoodType foodType, char symbol, int val) {
        this.foodType = foodType;
        this.symbol = symbol;
        this.val = val;
    }
}
