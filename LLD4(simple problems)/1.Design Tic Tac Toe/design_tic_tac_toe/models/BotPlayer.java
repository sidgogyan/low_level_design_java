package models;

import enums.BotDifficulty;
import factories.BotPlayingFactory;
import lombok.Getter;
import lombok.Setter;
import strategy.botPlayingStrategy.BotPlayingStrategy;

@Getter
@Setter
public class BotPlayer extends Player{

   private BotDifficulty botDifficulty;
    public BotPlayer(Symbol symbol, String name,BotDifficulty botDifficulty) {
        super(symbol, name);
        this.botDifficulty=botDifficulty;
    }

    @Override
    public Move makeMove(Board board) {
      BotPlayingStrategy botPlayingStrategy= BotPlayingFactory.getBotPlayeingStrategry(this.getBotDifficulty());
      return botPlayingStrategy.makeMove(this,board);
    }
}
