import controller.GameController;
import enums.BotDifficulty;
import enums.GameState;
import models.BotPlayer;
import models.Game;
import models.HumanPlayer;
import models.Player;

import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[]args){

        GameController gameController=GameController.getInstance();

        //player,no of dice,no of snack,size of board

        Player p1=new HumanPlayer("Siddharth","S");
        Player p2=new HumanPlayer("Deepak","D");
        Player p3=new BotPlayer(BotDifficulty.EASY,"Bot","B");
        List<Player>players= Arrays.asList(new Player[]{p1, p2, p3});
        int diceNumber=1;
        int snack=4;
        int ladder=5;
        int boardSize=10;
        Game game=gameController.startGame(players,boardSize,diceNumber,ladder,snack);

        gameController.displayBoard(game);


        while(gameController.getGameState(game)== GameState.IN_PROGRESS){
            gameController.makeMove(game);
        }


        System.out.println("GAME FINISHED "+gameController.getWinner(game).getName());


    }
}
