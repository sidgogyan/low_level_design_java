package models;

import enums.PlayerType;
import lombok.Getter;
import lombok.Setter;

import java.util.Scanner;

@Getter
@Setter
public abstract class Player {
    private String id;
    private int pos;
    private String name;
    private PlayerType playerType;

    public Player(String name, String id,PlayerType playerType) {
        this.playerType=playerType;
        this.id=id;
        this.name=name;
        this.pos=-1;
    }

    public int makeMove(Dice dice) {
        System.out.println(this.getName()+" Your Turn");
        System.out.println("Press 1 to make move");
        Scanner scn=new Scanner(System.in);
        int n=0;
       while(n!=1){
           n=scn.nextInt();
           return dice.rollDice();

       }

       return -1;

    }
}
