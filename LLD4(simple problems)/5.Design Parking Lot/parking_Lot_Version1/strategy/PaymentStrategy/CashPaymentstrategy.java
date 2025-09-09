package strategy.PaymentStrategy;

import enums.PaymentMode;
import enums.PaymentStatus;
import model.Payment;

public class CashPaymentstrategy implements PaymentStrategy{
    @Override
    public Payment makePayment(int amount) {
        Payment payment=new Payment(amount, PaymentMode.CASE, PaymentStatus.SUCCESS,"****");
        return payment;
    }
}
