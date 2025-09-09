package models;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Board {
    private Cell [][] board;
    private int size;

    public Board(int boardSize) {
        board=new Cell[boardSize][boardSize];
        size=boardSize;
        for(int i=0;i<size;i++){
            for(int j=0;j<size;j++){
                board[i][j]=new Cell();
            }
        }
    }

    public void displayBoard() {
        for(int i=0;i<size;i++){
            System.out.print("|");
            for(int j=0;j<size;j++){

                if(board[i][j].getPlayer()==null){
                    System.out.print("     |");
                }
                else{
                    System.out.print("  "+board[i][j].getPlayer().getSymbol().getVal()+"  |");
                }
            }
            System.out.println();
        }
    }
}
