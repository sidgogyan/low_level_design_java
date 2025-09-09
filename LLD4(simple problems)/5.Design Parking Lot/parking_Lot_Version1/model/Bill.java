package model;

import enums.BillStatus;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;
import java.util.List;

@Getter
@Setter
public class Bill extends BaseModel{
    private Date exitTime;
    private Ticket ticket;
    private Gate exitGate;
    private Operator generatedBy;
    private int amount;
    private List<Payment> payment;
    private BillStatus billStatus;

    public Bill(Date exitTime, Ticket ticket, Gate exitGate, Operator generatedBy, int amount, List<Payment> payment, BillStatus billStatus) {
        this.exitTime = exitTime;
        this.ticket = ticket;
        this.exitGate = exitGate;
        this.generatedBy = generatedBy;
        this.amount = amount;
        this.payment = payment;
        this.billStatus = billStatus;
    }

    @Override
    public String toString() {
        return "Bill{" +
                "exitTime=" + exitTime +
                ", exitGate=" + exitGate.getGateNumber() +
                ", generatedBy=" + generatedBy.getName() +
                ", amount=" + amount +
                ", payment=" + payment +
                ", billStatus=" + billStatus +
                '}';
    }
}
