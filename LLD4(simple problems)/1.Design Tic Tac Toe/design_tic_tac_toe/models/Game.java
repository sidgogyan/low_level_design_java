package models;

import enums.GameState;
import enums.PlayerType;
import exceptions.InvalidNumberOfPlayer;
import exceptions.InvalidSymbolException;
import exceptions.MoreThenOneBotException;
import lombok.Getter;
import lombok.Setter;
import strategy.WinningStrategy.WinningStrategy;

import java.util.*;

@Setter
@Getter
public class Game {
   private Board board;
   private Player winner;
   private List<Move> moves;
   private GameState gameState;
   private List<Player> players;
   private int currentPlayerIndex;
   private WinningStrategy winningStrategy;

    public Game(int boardSize, List<Player> players, WinningStrategy winningStrategy) {
        this.players=players;
        this.winningStrategy=winningStrategy;
        this.gameState=GameState.IN_PROGRESS;
        moves=new ArrayList<>();
        board=new Board(boardSize);
    }

    public  static Builder getBuilder(){
        return new Builder();
    }

    public void displayBoard() {
        board.displayBoard();
    }

    public void makeMove() {
        Player currentPlayer=players.get(currentPlayerIndex);
        Move move=currentPlayer.makeMove(board);
        moves.add(move);

       boolean isWinner=winningStrategy.checkWinner(board,move);

       if(isWinner){
           this.setWinner(currentPlayer);
           this.setGameState(GameState.SUCCESS);
           return;
       }


        if(moves.size()== board.getSize()* board.getSize()){
            this.setGameState(GameState.DRAW);
            return ;
        }

       board.displayBoard();

        currentPlayerIndex=(currentPlayerIndex+1)%players.size();
    }

    public void undo() {
        if(moves.size()==0){
            System.out.println("UNDO NOT POSSIBLE PLEASE MAKE MOVE FIRST");
            return;
        }

        Move lastMove=this.getMoves().getLast();
        this.getMoves().remove(moves.size()-1);
        winningStrategy.undo(lastMove,board);
        board.displayBoard();

        currentPlayerIndex=(currentPlayerIndex+players.size()-1)%players.size();
    }


    public static class Builder{
      private int boardSize;
      private List<Player> players;
      private WinningStrategy winningStrategy;

      private void validateBotPlayer(){
          int count=0;
          for(Player p:players){
              if(p.getPlayerType()== PlayerType.BOT) count++;
          }
          if(count>1){
              throw new MoreThenOneBotException("maximum one bot player Allowed");
          }
      }

        private void validateNoOfPlayer(){
           if(players.size()!=boardSize-1){
               throw new InvalidNumberOfPlayer("player should be one less the board Size");
           }
        }

        private void validateSymbol(){
            Set<Character> set=new HashSet<>();
            for(Player p:players){
                if(set.contains(p.getSymbol().getVal())){
                    throw new InvalidSymbolException("No Two Player Symbol Can Same");
                }
                set.add(p.getSymbol().getVal());
            }
        }

        private  void validate(){
          validateSymbol();
          validateBotPlayer();
          validateNoOfPlayer();
        }

       public Builder setBoardSize(int boardSize){
           this.boardSize=boardSize;
           return this;
       }

       public Builder setPlayers(List<Player> players){
        this.players=players;
        return this;
       }

       public Builder setWinningStrategy(WinningStrategy winningStrategy){
           this.winningStrategy=winningStrategy;
           return this;
       }

       public Game build(){
          validate();
         return new Game(boardSize,players,winningStrategy);
       }

   }
}
