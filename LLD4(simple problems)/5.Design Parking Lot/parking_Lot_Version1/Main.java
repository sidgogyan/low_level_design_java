import controller.ParkingLotManager;
import enums.VehicleType;
import model.*;

import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        ParkingLotManager parkingLotManager=ParkingLotManager.getInstance();


        //no of floor
        //no of entry gate
        //no of exit gate
        //HashMap<VehicleType,Integer>
        //each gate have one operator
        int noOfFloor=5;
        int noOfEntryGate=3;
        int noOfExitGate=2;
        Map<VehicleType,Integer> vehicleTypeSlotsMap=new HashMap<>();
        vehicleTypeSlotsMap.put(VehicleType.CAR,50);
        vehicleTypeSlotsMap.put(VehicleType.BIKE,20);
        vehicleTypeSlotsMap.put(VehicleType.BICYCLE,10);
        vehicleTypeSlotsMap.put(VehicleType.OTHERS,30);
        String address="WTP JAIPUR";
       ParkingLot parkingLot = parkingLotManager.initParkingLot(noOfFloor,noOfEntryGate,noOfExitGate,vehicleTypeSlotsMap,address);




       // vechile will come

        Vehicle vehicle=new Vehicle("A2BC","Siddharth",VehicleType.CAR);

      Gate entryGate=  parkingLotManager.getRandomEntryGate(parkingLot);
      Ticket ticket= parkingLotManager.entryVehicle(parkingLot,vehicle,entryGate);

       System.out.println(ticket);


        Gate exitGate=  parkingLotManager.getRandomExitGate(parkingLot);
       //vehicle Exit
      Bill bill= parkingLotManager.exitVehicle(parkingLot,ticket,exitGate);
      System.out.println(bill);

    }
}
