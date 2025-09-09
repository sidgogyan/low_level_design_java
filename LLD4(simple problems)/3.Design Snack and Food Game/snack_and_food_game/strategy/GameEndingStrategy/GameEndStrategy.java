package strategy.GameEndingStrategy;

import models.Board;
import models.Snack;

public interface GameEndStrategy {

    boolean checkGameEnded(Board board, Snack snack,int pos);
}
