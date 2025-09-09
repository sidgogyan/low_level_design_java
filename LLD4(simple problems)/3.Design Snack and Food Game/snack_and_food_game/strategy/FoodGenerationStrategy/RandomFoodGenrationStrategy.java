package strategy.FoodGenerationStrategy;

import enums.CellState;
import enums.FoodType;
import factories.FoodGenerateFactory;
import models.Board;
import models.Cell;
import models.Food;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

public class RandomFoodGenrationStrategy  implements  FoodGenerateStartegy{


    List<FoodType> foodTypes;

   public RandomFoodGenrationStrategy(){
        foodTypes= Arrays.asList(new FoodType[]{FoodType.BRONZE,FoodType.DIAMOND,FoodType.SILVER,FoodType.GOLD});
    }

    @Override
    public void generateFood(Board board) {
       /// Gnnerate random index of food
        int min = 0;
        int max = foodTypes.size()-1;

        Random random = new Random();
        int idx = random.nextInt(max - min + 1) + min;


        Food food= FoodGenerateFactory.getFood(foodTypes.get(idx));

        //Generate Random pos;
        min=0;
        max=board.getSize()* board.getSize()-1;

        int pos = random.nextInt(max - min + 1) + min;

        int []cord=board.getRowCol(pos);

        Cell cell=board.getBoard()[cord[0]][cord[1]];

        if(cell.getCellState()== CellState.HASFOOD || cell.getCellState()==CellState.HASSNACK ){
            generateFood(board);
        }
        else{
            cell.setCellState(CellState.HASFOOD);
            cell.setFood(food);
        }

    }
}
