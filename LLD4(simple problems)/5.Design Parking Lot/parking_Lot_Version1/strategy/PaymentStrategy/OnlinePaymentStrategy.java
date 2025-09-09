package strategy.PaymentStrategy;

import enums.PaymentMode;
import enums.PaymentStatus;
import model.Payment;

public class OnlinePaymentStrategy implements PaymentStrategy{
    @Override
    public Payment makePayment(int amount) {
        //call third Party

        Payment payment=new Payment(amount, PaymentMode.ONLINE, PaymentStatus.SUCCESS,"jdhjhdjshh");
        return payment;
    }
}
