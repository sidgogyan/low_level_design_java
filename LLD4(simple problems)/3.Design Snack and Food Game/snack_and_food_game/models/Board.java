package models;

import enums.CellState;
import enums.Direction;
import enums.GameState;
import lombok.Getter;
import lombok.Setter;
import strategy.FoodGenerationStrategy.FoodGenerateStartegy;
import strategy.FoodGenerationStrategy.RandomFoodGenrationStrategy;

@Getter
@Setter
public class Board {
    private int size;
    private Cell[][] board;

    public Board(int boardSize, int initialNumberOfFood, Snack snack) {
        this.size=boardSize;
        this.board=new Cell[boardSize][boardSize];
        for(int i=0;i<size;i++){
            for(int j=0;j<size;j++){
                board[i][j]=new Cell(CellState.EMPTY);
            }
        }

        generateSnack(snack);
        generateFood(initialNumberOfFood);


    }

    public void generateFood(int initalNumberOfFood){

        while(initalNumberOfFood>0){

            FoodGenerateStartegy foodGenerateStartegy=new RandomFoodGenrationStrategy();

            foodGenerateStartegy.generateFood(this);

            initalNumberOfFood--;

        }
    }

   public int[] getRowCol(int pos){
        int row=pos/size;
        int col=pos%size;
        return new int[]{row,col};
    }

    public void generateSnack(Snack snack){


        int [] cords=getRowCol(snack.snackhead);

        board[cords[0]][cords[1]].setCellState(CellState.HASSNACK);
        board[cords[0]][cords[1]].setSnack(snack);

    }


    public void displayBoard(){
        for(int i=0;i<size;i++){
            System.out.print("| ");
            for(int j=0;j<size;j++){
                if(board[i][j].getCellState()==CellState.EMPTY){
                    System.out.print("     |");
                }
                else if(board[i][j].getCellState()==CellState.HASSNACK){

                    System.out.print("_____|");
                }
                else{
                    System.out.print("  "+ board[i][j].getFood().getSymbol()  +"  |");
                }

            }
            System.out.println();
        }
    }


    public boolean checkValidPosition(int nextPosition) {
        if(nextPosition>=0 && nextPosition<=size*size-1){
            return true;
        }
        return false;
    }
}
