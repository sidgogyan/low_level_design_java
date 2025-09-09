package models;

import enums.PlayerType;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class HumanPlayer extends Player{

    public HumanPlayer(String name,String id) {
        super(name,id, PlayerType.HUMAN);
    }
}
