package models;

import enums.CellState;
import enums.Direction;
import lombok.Getter;
import lombok.Setter;
import strategy.FoodGenerationStrategy.FoodGenerateStartegy;
import strategy.FoodGenerationStrategy.RandomFoodGenrationStrategy;
import strategy.GameEndingStrategy.GameEndStrategy;
import strategy.GameEndingStrategy.SimpleGameEndStrategy;

import java.util.List;
import java.util.Scanner;

@Getter
@Setter
public  class Player {
    String name;

    public Player(String name) {
        this.name = name;
    }





    public int makeMove(Board board, Snack snack) {

        while (true) {
            Scanner scn = new Scanner(System.in);
            List<Direction> availabledirection = snack.getAvailableDirection(board, snack);
            System.out.println("Available Directions Is " + availabledirection);
            System.out.println("Press 0 to " + (int) (availabledirection.size() - 1) + "Move any directions");
            int n = scn.nextInt();
            if (n < 0 || n >= availabledirection.size()) {
                System.out.println("Invalid Move Please Try Again");
                continue;
            }

          int nextPosition=snack.getNextPosition(board, availabledirection.get(n));

            GameEndStrategy gameEndStrategy=new SimpleGameEndStrategy();
           boolean check=gameEndStrategy.checkGameEnded(board,snack,nextPosition);


           if(!check){
               return -1;
           }

           else{
               int []cords=board.getRowCol(nextPosition);
               Cell cell=board.getBoard()[cords[0]][cords[1]];


               if(cell.getCellState()==CellState.EMPTY){

                   cell.setCellState(CellState.HASSNACK);
                   cell.setSnack(snack);


                   snack.setSnackhead(nextPosition);
                   snack.setDirection(availabledirection.get(n));
                   snack.getSnackpos().add(nextPosition);


                   int rn=snack.getSnackpos().remove();
                   int [] rcords=board.getRowCol(rn);
                   board.getBoard()[rcords[0]][rcords[1]].setSnack(null);
                   board.getBoard()[rcords[0]][rcords[1]].setCellState(CellState.EMPTY);
                   return 0;


               }
               else{

                   cell.setCellState(CellState.HASSNACK);
                   cell.setSnack(snack);
                   Food food=cell.getFood();
                   cell.setFood(null);


                   snack.setSnackhead(nextPosition);
                   snack.setDirection(availabledirection.get(n));
                   snack.getSnackpos().add(nextPosition);


                   FoodGenerateStartegy foodGenerateStartegy=new RandomFoodGenrationStrategy();
                   foodGenerateStartegy.generateFood(board);
                   return food.getVal() ;



               }
           }

        }
    }
}
