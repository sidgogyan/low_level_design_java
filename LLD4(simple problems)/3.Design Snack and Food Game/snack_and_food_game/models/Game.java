package models;

import enums.Direction;
import enums.GameState;
import lombok.Getter;
import lombok.Setter;
import strategy.FoodGenerationStrategy.FoodGenerateStartegy;
import strategy.FoodGenerationStrategy.RandomFoodGenrationStrategy;

@Getter
@Setter
public class Game {
   private Player player;
   private Board board;
   private int score;
   private GameState gameState;
   private Snack snack;



    private Game(Player player, int boardSize, int initialNumberOfFood, int snackStartPosition, Direction startSnackDirection) {
        this.score=0;
        this.gameState=GameState.IN_PROGRESS;
        this.player=player;
        this.snack= new Snack(snackStartPosition,startSnackDirection);
        this.board=new Board(boardSize,initialNumberOfFood,this.snack);

    }

    public  static Builder getBuilder(){
        return new Builder();
    }

    public void displayBoard() {
        board.displayBoard();
    }

    public void makeMove() {
       int res= player.makeMove(board,snack);
       if(res==-1){
           this.setGameState(GameState.ENDED);
       }
       else{
           this.setScore(this.getScore()+res);

       }

    }


    public static class Builder{
        int initialNumberOfFood;
        int boardSize;
        Player player;
        Direction statSnackDirection;
        int snackStartPosition;

        public Builder setPlayer(Player player){
            this.player=player;
            return this;
        }

        public Builder setBoardSize(int boardSize){
            this.boardSize=boardSize;
            return this;
        }

        public Builder setInitialNumberOfFood(int initialNumberOfFood){
            this.initialNumberOfFood=initialNumberOfFood;
            return this;
        }

        public Builder setStartSnackDirection(Direction direction){
            this.statSnackDirection=direction;
            return this;
        }

        public Builder setStartSnackPosition(int pos){
            this.snackStartPosition=pos;
            return this;
        }

        public Game build(){
            //validation
          return new Game(player,boardSize,initialNumberOfFood,snackStartPosition,statSnackDirection);
        }

    }


}
