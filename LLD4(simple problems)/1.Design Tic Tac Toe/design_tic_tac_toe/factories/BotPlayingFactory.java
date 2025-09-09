package factories;

import enums.BotDifficulty;
import exceptions.InvalidBotDifficulityException;
import strategy.botPlayingStrategy.BotPlayingStrategy;
import strategy.botPlayingStrategy.EasyBoatPlayingStrategy;

public class BotPlayingFactory {
    public static BotPlayingStrategy getBotPlayeingStrategry(BotDifficulty botDifficulty){
        if(botDifficulty==BotDifficulty.EASY){
            return new EasyBoatPlayingStrategy();
        }
        else{
            throw new InvalidBotDifficulityException("Bot Difficulty not Valid");
        }
    }
}
