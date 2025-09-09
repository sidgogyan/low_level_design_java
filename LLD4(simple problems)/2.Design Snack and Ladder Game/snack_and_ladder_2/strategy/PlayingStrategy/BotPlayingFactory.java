package strategy.PlayingStrategy;

import enums.BotDifficulty;

public class BotPlayingFactory {

    public static BotPlayingStrategy getBotplayingStrategy(BotDifficulty botDifficulty){
        if(botDifficulty==BotDifficulty.EASY){
            return new EasyBotPlayingStrategy();
        }
        else{
            System.out.println("Invalid bot difficulty");
        }
        return null;
    }
}
