package models;

import enums.Direction;
import lombok.Getter;
import lombok.Setter;

import java.util.*;

@Setter
@Getter
public class Snack {
    Queue<Integer> snackpos;
    int snackhead;
    Direction direction;

    public Snack(int snackhead,Direction direction) {
        this.snackpos = new ArrayDeque<>();
        this.snackpos.add(snackhead);
        this.snackhead = snackhead;
        this.direction=direction;

    }

    private Direction getOppositeDirection(Direction direction){
        if(direction==Direction.UP) return Direction.DOWN;
        if(direction==Direction.DOWN) return Direction.UP;
        if(direction==Direction.RIGHT) return Direction.LEFT;
        return Direction.RIGHT;

    }

    public List<Direction> getAvailableDirection(Board board, Snack snack) {
        List<Direction> directions = new ArrayList<>(Arrays.asList(
                Direction.UP, Direction.DOWN, Direction.LEFT, Direction.RIGHT
        ));
        int[]cords=board.getRowCol(snackhead);
        System.out.println("Snack is Moving "+direction);
        System.out.println("Snack current head is "+cords[0]+" "+cords[1]);
        directions.remove(getOppositeDirection(direction));
       return directions;
    }

    public int getNextPosition(Board board,Direction direction) {

        if(direction==Direction.RIGHT){
            return this.snackhead+1;
        }
        else if(direction==Direction.DOWN){
            return this.snackhead+board.getSize();
        }
        else if(direction==Direction.UP){
            return this.snackhead- board.getSize();
        }
        else{
            return this.snackhead-1;
        }

    }
}
