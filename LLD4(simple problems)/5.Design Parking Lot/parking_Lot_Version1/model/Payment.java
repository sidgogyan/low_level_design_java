package model;

import enums.PaymentMode;
import enums.PaymentStatus;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Payment extends BaseModel {
    private int amount;
    private PaymentMode paymentMode;
    private PaymentStatus paymentStatus;
    private String refernceId;

    public Payment(int amount, PaymentMode paymentMode, PaymentStatus paymentStatus, String refernceId) {
        super();
        this.amount = amount;
        this.paymentMode = paymentMode;
        this.paymentStatus = paymentStatus;
        this.refernceId = refernceId;
    }

    @Override
    public String toString() {
        return "Payment{" +
                "amount=" + amount +
                ", paymentMode=" + paymentMode +
                ", paymentStatus=" + paymentStatus +
                ", refernceId='" + refernceId + '\'' +
                '}';
    }
}
