package models;

import java.util.Random;

public class Dice {
    int min;
    int max;

    public Dice(int diceNumber) {
        min = diceNumber;
        max = 6 * diceNumber;
    }

    public int rollDice() {
        Random r = new Random();
       int val= r.nextInt(max - min) + min;

        System.out.println("Dice rolled "+val);
        return val;

    }
}
