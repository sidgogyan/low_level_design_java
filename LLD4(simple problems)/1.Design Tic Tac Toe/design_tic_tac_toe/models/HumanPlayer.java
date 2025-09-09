package models;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class HumanPlayer extends Player{

    public HumanPlayer(Symbol symbol, String name) {
        super(symbol, name);
    }
}
