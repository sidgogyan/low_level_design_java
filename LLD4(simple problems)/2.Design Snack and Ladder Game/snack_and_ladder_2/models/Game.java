package models;

import enums.GameState;
import enums.PlayerType;
import exceptions.BotCountException;
import exceptions.InvalidBoardSizeException;
import exceptions.InvalidDiceNumberException;
import exceptions.SnackAndLadderIsTooHuge;
import lombok.Getter;
import lombok.Setter;
import strategy.WinningStrategy.OnePlayerWinningStrategy;
import strategy.WinningStrategy.WinningStrategy;

import java.util.List;

@Getter
@Setter
public class Game {
    List<Player> players;
    Player Winner;
    int currentPlayerIndex;
    Board board;
    Dice dice;
    WinningStrategy winningStrategy;
    GameState gameState;

    private Game(List<Player> players, int boardSize, int diceNumber, int snacks, int ladders) {
        this.players=players;
        dice=new Dice(diceNumber);
        board=new Board(boardSize,snacks,ladders);
        winningStrategy=new OnePlayerWinningStrategy();
        gameState=GameState.IN_PROGRESS;
    }

    public static Builder getBuilder(){
        return new Builder();
    }

    public void displayBoard() {
        board.displayBoard();
    }

    public void makeMove() {
        Player currentPlayer=players.get(currentPlayerIndex);
       int jump=currentPlayer.makeMove(dice);

       int nextpos=currentPlayer.getPos()+jump;
       //check winner
       boolean res=winningStrategy.checkWinner(board.getSize(),nextpos);
       if(res){
           this.setGameState(GameState.SUCCESS);
           this.setWinner(currentPlayer);
           return;
       }

        int[]rowcol= board.getrowCol(nextpos);
        Cell cell=board.getBoard()[rowcol[0]][rowcol[1]];

       if(cell.getSnack()!=null){
           System.out.println("Snack bite as pos "+nextpos+" Player "+currentPlayer.getName());
           nextpos=cell.getSnack().end;
       }
       else if(cell.getLadder()!=null){
           System.out.println("ladder at pos "+nextpos+" Player "+currentPlayer.getName());
           nextpos=cell.getLadder().end;
       }

       currentPlayer.setPos(nextpos);

      currentPlayerIndex=  (currentPlayerIndex+1)%players.size();
    }


    public static class Builder{
        private List<Player> players;
        private int boardSize;
        private int diceNumber;
        private int snacks;
        private int ladders;

        public Builder setPlayers(List<Player> players){
            this.players=players;
            return this;
        }

        public Builder setBoardSize(int boardSize){
            this.boardSize=boardSize;
            return this;
        }
        public Builder setDiceNumber(int diceNumber){
            this.diceNumber=diceNumber;
            return this;
        }

        public Builder setSnacks(int snacks){
            this.snacks=snacks;
            return this;
        }

        public Builder setLadders(int ladders){
            this.ladders=ladders;
            return this;
        }

        private void validateBotCount(){
            int count=0;
            for(Player p:players){
                if(p.getPlayerType()== PlayerType.BOT){
                    count++;
                }
            }
            if(count>1){
                throw new BotCountException("Bot count is more then 1");
            }
        }

        private void validateboardSize(){
           if(boardSize<3){
               throw new InvalidBoardSizeException("Board size at least 3");
           }
        }

        private void validateLadderandSnack(){
            int max=(boardSize*boardSize-2)/2;
            if(snacks+ladders>max){
                throw new SnackAndLadderIsTooHuge("Please Use Smallnumber of snacks and ladder for better experience of Game");
            }
        }

        private void validateDiceCount(){


            if(diceNumber<1 || diceNumber>boardSize){
                throw new InvalidDiceNumberException("For Better Dice Number use Number from "+1+" to "+diceNumber);
            }
        }

        private void validate(){
            validateBotCount();
            validateboardSize();
            validateLadderandSnack();
            validateDiceCount();
        }

        public Game build(){
            validate();
            return new Game(players,boardSize,diceNumber,snacks,ladders);
        }



    }
}
