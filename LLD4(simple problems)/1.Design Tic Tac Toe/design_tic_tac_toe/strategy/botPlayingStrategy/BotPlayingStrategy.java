package strategy.botPlayingStrategy;

import models.Board;
import models.BotPlayer;
import models.Move;

public interface BotPlayingStrategy {



    Move makeMove(BotPlayer botPlayer, Board board);
}
