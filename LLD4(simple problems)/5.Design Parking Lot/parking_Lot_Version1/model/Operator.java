package model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Operator extends BaseModel {
    private int employeeId;
    private String name;

    public Operator(int employeeId, String name) {
        super();
        this.employeeId = employeeId;
        this.name = name;
    }

    @Override
    public String toString() {
        return "Operator{" +
                "employeeId=" + employeeId +
                ", name='" + name + '\'' +
                '}';
    }
}
