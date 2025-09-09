package strategy.WinningStrategy;

public class OnePlayerWinningStrategy implements WinningStrategy{
    @Override
    public boolean checkWinner(int boardSize, int pos) {
        if(pos>=boardSize*boardSize-1){
            return  true;
        }
        return  false;
    }
}
