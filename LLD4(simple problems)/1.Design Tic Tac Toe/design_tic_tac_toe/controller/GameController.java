package controller;

import enums.GameState;
import models.Game;
import models.Player;
import strategy.WinningStrategy.WinningStrategy;

import java.util.List;

public class GameController {
    private static volatile GameController instance;

    private GameController(){}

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

    public  Game startGame(List<Player> players, int boardSize, WinningStrategy winningStrategy) {
      return
              Game.
                      getBuilder().
                      setPlayers(players).
                      setBoardSize(boardSize).
                      setWinningStrategy(winningStrategy).
                      build();
    }

    public void displayBoard(Game game) {
        game.displayBoard();
    }

    public GameState getGameState(Game game) {
       return game.getGameState();

    }
    public Player getGameWinner(Game game){
        return game.getWinner();
    }

    public void makeMove(Game game) {
        game.makeMove();
    }

    public void undo(Game game){
        game.undo();

    }
}
