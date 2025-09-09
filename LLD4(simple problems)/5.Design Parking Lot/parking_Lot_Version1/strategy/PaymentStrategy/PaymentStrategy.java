package strategy.PaymentStrategy;

import model.Payment;

public interface PaymentStrategy {

    public Payment makePayment(int Amount);
}
