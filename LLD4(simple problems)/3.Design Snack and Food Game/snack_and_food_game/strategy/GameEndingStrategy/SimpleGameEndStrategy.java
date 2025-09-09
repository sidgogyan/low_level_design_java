package strategy.GameEndingStrategy;

import enums.CellState;
import models.Board;
import models.Cell;
import models.Snack;

public class SimpleGameEndStrategy implements GameEndStrategy{
    @Override
    public boolean checkGameEnded(Board board, Snack snack, int pos) {
        boolean check=board.checkValidPosition(pos);
        if(!check){
            return false;
        }
        int []cords=board.getRowCol(pos);
        Cell cell=board.getBoard()[cords[0]][cords[1]];

        if(cell.getCellState()== CellState.HASSNACK){
            return false;
        }

        return true;
    }
}
