package models;

import enums.BotDifficulty;
import enums.PlayerType;
import lombok.Getter;
import lombok.Setter;
import strategy.PlayingStrategy.BotPlayingFactory;
import strategy.PlayingStrategy.BotPlayingStrategy;

@Getter
@Setter
public class BotPlayer extends Player {
    BotDifficulty botDifficulty;

    public BotPlayer(BotDifficulty botDifficulty,String name,String id) {
        super(name,id, PlayerType.BOT);
        this.botDifficulty = botDifficulty;
    }

    @Override
    public int makeMove(Dice dice){
        System.out.println("boat is playing"+ this.getName());
       BotPlayingStrategy botPlayingStrategy= BotPlayingFactory.getBotplayingStrategy(this.getBotDifficulty());
      return botPlayingStrategy.play(dice);


    }
}
