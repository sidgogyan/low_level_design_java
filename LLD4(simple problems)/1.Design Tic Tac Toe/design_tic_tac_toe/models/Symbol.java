package models;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Symbol {
    char val;

    public Symbol(char val) {
        this.val = val;
    }
}
