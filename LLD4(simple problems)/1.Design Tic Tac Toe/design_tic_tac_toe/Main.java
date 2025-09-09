import controller.GameController;
import enums.BotDifficulty;
import enums.GameState;
import models.*;
import strategy.WinningStrategy.RowColDigonalWinningStrategy;
import strategy.WinningStrategy.WinningStrategy;

import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[]args){
        GameController gameController=GameController.getInstance();

        Player p1=new HumanPlayer(new Symbol('X'),"SIDDHARTH");
        Player p2=new BotPlayer(new Symbol('O'),"Deepak", BotDifficulty.EASY);
        List<Player> players= Arrays.asList(new Player[]{p1,p2});
        int boardsize=3;
        WinningStrategy winningStrategy=new RowColDigonalWinningStrategy(boardsize);
        Game game=gameController.startGame(players,boardsize,winningStrategy);

        gameController.displayBoard(game);
//        Scanner scn=new Scanner(System.in);

        while(gameController.getGameState(game)== GameState.IN_PROGRESS){
//            int n=scn.nextInt();
//            if(n==1){
//                gameController.makeMove(game);
//            }
//            else{
//                gameController.undo(game);
//            }

            gameController.makeMove(game);


        }

        if(gameController.getGameState(game)==GameState.DRAW){
            System.out.println("GAME IS DRAW");
        }
        else{
           System.out.println("WOOO we got the winner "+gameController.getGameWinner(game).getName());
        }

    }
}
