package models;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class Move {
   private Cell cell;
   private Player player;
   private int row;
   private int col;

    public Move(Cell cell, Player player,int row,int col) {
        this.cell = cell;
        this.player = player;
        this.row=row;
        this.col=col;
    }
}
