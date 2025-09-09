package strategy.FeeCalculationStrategy;

import enums.VehicleType;
import model.Ticket;

import java.util.Date;

public class TimeAndVehicleTypeFeeCalulationStrategy implements FeeCalculationStrategy{
    @Override
    public int calculateFees(Ticket ticket, Date exitTime) {
        int fees=10;

        //this if else can be adjust at time of vehicle Type
        if(ticket.getVehicle().getVehicleType()== VehicleType.BICYCLE) fees+=10;
        else if(ticket.getVehicle().getVehicleType()== VehicleType.BIKE) fees+=20;
        else if(ticket.getVehicle().getVehicleType()== VehicleType.CAR) fees+=50;
        else fees+=100;


        long milliseconds = exitTime.getTime() - ticket.getEntryTime().getTime();
        long hours = milliseconds / (1000 * 60 * 60);
        if(hours>2){
          fees+=30;
        }

        return fees;


    }
}
