package model;

import enums.BillStatus;
import enums.ParkingSlotStatus;
import enums.PaymentMode;
import factories.PaymentStrategyFactory;
import lombok.Getter;
import lombok.Setter;
import strategy.FeeCalculationStrategy.FeeCalculationStrategy;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Scanner;

@Getter
@Setter
public class Ticket extends BaseModel{
    private String ticketNumber;
    private Date entryTime;
    private Operator operator;
    private Gate entryGate;
    private Vehicle vehicle;
    private ParkingSlot parkingSlot;

    public Ticket(Vehicle vehicle, ParkingSlot parkingSlot, Gate entryGate) {
        super();
        this.ticketNumber=this.getId()+"";
        this.entryGate=entryGate;
        this.operator=entryGate.getOperator();
        this.vehicle=vehicle;
        this.parkingSlot=parkingSlot;
        this.entryTime=new Date();
    }


    public Bill exitVehicle(Gate exitGate, FeeCalculationStrategy feeCalculationStrategy) {

        this.getParkingSlot().setVehicle(null);
        this.getParkingSlot().setParkingSlotStatus(ParkingSlotStatus.OPEN);


        Date exitTime=new Date();
       int fees=feeCalculationStrategy.calculateFees(this,exitTime);


       System.out.println("Your Fess Is "+ fees);



       Scanner scn=new Scanner(System.in);
       int amount=0;
        List<Payment> payments=new ArrayList<>();
       while(amount<fees){

           System.out.println("Please Make Payment "+(int)(fees-amount)+" Choose 1 for CASH "+" Choose 2 for ONLINE");
           int n=scn.nextInt();

           if(n==1){
             System.out.println("Enter Amount");
               int payingamount=scn.nextInt();
               Payment payment= PaymentStrategyFactory.getPaymentStrategy(PaymentMode.CASE).makePayment(payingamount);
               amount+=payment.getAmount();
               payments.add(payment);
           }
           else if(n==2){

               int payingamount=scn.nextInt();
               Payment payment= PaymentStrategyFactory.getPaymentStrategy(PaymentMode.ONLINE).makePayment(payingamount);
               amount+=payment.getAmount();
               payments.add(payment);
           }
           else{

               System.out.println("invalid Payment Method Try Again");
           }

       }

       System.out.println("Payment is done"+payments);


     return new Bill(exitTime,this,exitGate,exitGate.getOperator(),fees,payments, BillStatus.PAID);
    }

    @Override
    public String toString() {
        return "Ticket{" +
                "ticketNumber='" + ticketNumber + '\'' +
                ", entryTime=" + entryTime +
                ", operator=" + operator +
                ", entryGate=" + entryGate +
                ", vehicle=" + vehicle +
                ", parkingSlot=" + parkingSlot +
                '}';
    }


}
