package model;

import enums.GateStatus;
import enums.GateType;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Gate extends BaseModel {
    private int gateNumber;
    private Operator operator;
    private GateType gateType;
    private GateStatus gateStatus;

    public Gate(int gateNumber, GateType gateType) {
        super();
        this.gateNumber=gateNumber;
        this.gateType=gateType;
        this.gateStatus=GateStatus.OPEN;
        this.operator=new Operator(gateNumber,gateNumber+" "+gateType.toString()+" Operator");

    }

    @Override
    public String toString() {
        return "Gate{" +
                "gateNumber=" + gateNumber +
                ", operator=" + operator.getName() +
                ", gateType=" + gateType +
                ", gateStatus=" + gateStatus +
                '}';
    }
}
