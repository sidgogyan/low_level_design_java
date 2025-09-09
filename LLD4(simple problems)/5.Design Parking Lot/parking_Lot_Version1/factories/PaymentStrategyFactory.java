package factories;

import enums.PaymentMode;
import strategy.PaymentStrategy.CashPaymentstrategy;
import strategy.PaymentStrategy.OnlinePaymentStrategy;
import strategy.PaymentStrategy.PaymentStrategy;

public class PaymentStrategyFactory {

    public static PaymentStrategy getPaymentStrategy(PaymentMode paymentMode){
        if(paymentMode==PaymentMode.CASE){
            return new CashPaymentstrategy();
        }
        else{
            return new OnlinePaymentStrategy();
        }
    }
}
