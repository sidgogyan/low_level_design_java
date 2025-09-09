package strategy.botPlayingStrategy;

import enums.CellState;
import models.Board;
import models.BotPlayer;
import models.Cell;
import models.Move;


import java.util.Random;
import java.util.Scanner;

public class EasyBoatPlayingStrategy implements BotPlayingStrategy{

    private static int getRandomNumber(int min, int max) {
        if (min >= max) {
            throw new IllegalArgumentException("Max must be greater than min!");
        }

        Random random = new Random();
        return random.nextInt((max - min) + 1) + min;
    }

    @Override
    public Move makeMove(BotPlayer botPlayer, Board board) {
        System.out.println(botPlayer.getName()+ "Make Move");


        while(true){
            int min = 1;  // Minimum value (inclusive)
            int max = board.getSize()-1; // Maximum value (inclusive)

            // Generate a random number between min and max
            int x = getRandomNumber(min, max);
            int y=getRandomNumber(min,max);

            if(x<0 || y<0 || x>=board.getSize() || y>= board.getSize() || board.getBoard()[x][y].getCellState()!= CellState.EMPTY){
                continue;
            }

            Cell cell=board.getBoard()[x][y];
            cell.setPlayer(botPlayer);
            cell.setCellState(CellState.FILLED);

            Move move=new Move(cell,botPlayer,x,y);
            return  move;

        }
    }
}
