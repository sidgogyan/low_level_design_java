package controller;

import enums.GameState;
import models.Game;
import models.Player;

import java.util.List;

public class GameController {
    private static volatile GameController instance;

    private GameController(){

    }

    public static GameController getInstance(){
        if(instance==null){
            synchronized (GameController.class){
                if(instance==null){
                    instance=new GameController();
                }
            }
        }
        return  instance;
    }

    public Game startGame(List<Player> players, int boardSize, int diceNumber, int ladder, int snack) {

       return Game.getBuilder().
               setPlayers(players).
               setBoardSize(boardSize).
               setDiceNumber(diceNumber).
               setSnacks(snack).
               setLadders(ladder).
               build();
    }

    public void displayBoard(Game game) {
        game.displayBoard();
    }

    public GameState getGameState(Game game) {
       return game.getGameState();
    }

    public void makeMove(Game game) {
        game.makeMove();
    }

    public  Player getWinner(Game game){
        return game.getWinner();
    }
}
