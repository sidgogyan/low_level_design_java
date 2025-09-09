package models;

import enums.CellState;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class Cell {
    private CellState cellState;
    private Snack snack;
    private Food food;

    public Cell(CellState cellState) {
        this.cellState = cellState;
    }
}
