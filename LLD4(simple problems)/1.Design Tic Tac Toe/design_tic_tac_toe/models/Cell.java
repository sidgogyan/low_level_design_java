package models;

import enums.CellState;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Cell {
    Player player;
    CellState cellState;

    public Cell() {
        cellState=CellState.EMPTY;
    }
}
