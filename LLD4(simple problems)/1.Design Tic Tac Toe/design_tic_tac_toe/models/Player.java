package models;

import enums.CellState;
import enums.PlayerType;
import lombok.Getter;
import lombok.Setter;

import java.util.Scanner;

@Getter
@Setter
public abstract class Player {
    private String name;
    private Symbol symbol;
    private PlayerType playerType;

    public Player(Symbol symbol, String name) {
        this.symbol = symbol;
        this.name = name;
    }

    public Move makeMove(Board board) {
        System.out.println(this.getName()+ "Make Move");
        System.out.println("Enter cordinates of board to make a move");
        Scanner scn=new Scanner(System.in);

        while(true){
            int x=scn.nextInt();
            int y=scn.nextInt();
            if(x<0 || y<0 || x>=board.getSize() || y>= board.getSize() || board.getBoard()[x][y].getCellState()!= CellState.EMPTY){
                System.out.println("Invalid Move Please Try Again");
                continue;
            }

            Cell cell=board.getBoard()[x][y];
            cell.setPlayer(this);
            cell.setCellState(CellState.FILLED);

            Move move=new Move(cell,this,x,y);
            return  move;

        }
    }
}
