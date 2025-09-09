import controllers.GameController;
import enums.Direction;
import enums.GameState;
import models.Game;
import models.Player;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        GameController gameController=GameController.getInstance();
        Player p=new Player("Siddharth");
        int boardSize=3;
        int initalNoOfFoods=1;
        int snackStartPos=4;
        Direction startDirection=Direction.RIGHT;


       Game game= gameController.startGame(p,boardSize,initalNoOfFoods,snackStartPos,startDirection);

        gameController.displayBoard(game);

        Scanner scn=new Scanner(System.in);
        while(gameController.getGameState(game)== GameState.IN_PROGRESS){
            gameController.makeMove(game);
            gameController.displayBoard(game);
        }

        System.out.println("Game Ended Your Score Is"+gameController.getScore(game));
    }
}
