package strategy.PlayingStrategy;

import models.Dice;

public class EasyBotPlayingStrategy implements BotPlayingStrategy {

    @Override
    public int play(Dice dice) {
        System.out.println("EASY BOT IS PLAYING");
        return dice.rollDice();
    }
}
