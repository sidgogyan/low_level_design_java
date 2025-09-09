package strategy.FeeCalculationStrategy;

import model.Ticket;

import java.util.Date;

public interface FeeCalculationStrategy {

    public  int calculateFees(Ticket ticket, Date exitTime);
}
