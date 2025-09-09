package controllers;

import enums.Direction;
import enums.GameState;
import models.Game;
import models.Player;

public class GameController {
    private static volatile GameController instance;


    public static GameController getInstance(){
        if(instance==null){
            synchronized (GameController.class){
                if(instance==null){
                    instance=new GameController();
                }
            }
        }

        return instance;
    }

    public Game startGame(Player player, int boardSize, int initialNoOfFoods, int snackStartPos, Direction startDirection) {
            return Game.
                    getBuilder().
                    setPlayer(player).
                    setBoardSize(boardSize).
                    setInitialNumberOfFood(initialNoOfFoods).
                    setStartSnackDirection(startDirection).
                    setStartSnackPosition(snackStartPos).
                    build();
    }

    public void displayBoard(Game game) {
        game.displayBoard();
    }

    public int getScore(Game game) {
        return game.getScore();
    }

    public GameState getGameState(Game game) {
        return game.getGameState();
    }

    public void makeMove(Game game) {
        game.makeMove();

    }
}
