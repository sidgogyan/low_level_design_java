package controller;

import enums.VehicleType;
import model.*;

import java.util.Map;

public class ParkingLotManager {
    private static volatile ParkingLotManager instance;

    private ParkingLotManager(){};


    public static ParkingLotManager getInstance(){
        if(instance==null){
            synchronized (ParkingLotManager.class){
                if(instance==null){
                    instance=new ParkingLotManager();
                }
            }
        }
        return instance;
    }

    public ParkingLot initParkingLot(int noOfFloor, int noOfEntryGate, int noOfExitGate, Map<VehicleType, Integer> vehicleTypeSlotsMap, String address) {

     return  ParkingLot.getBuilder().
             setAddress(address).
             setNoOfFloors(noOfFloor).
             setNoOfEntryGate(noOfEntryGate).
             setNoOfExitGate(noOfExitGate).
             setVehicleTypeSlotsMap(vehicleTypeSlotsMap).
             build();

    }

    public Ticket entryVehicle(ParkingLot parkingLot, Vehicle vehicle, Gate entryGate) {
       return parkingLot.entryVehicle(vehicle,entryGate);
    }

    public Gate getRandomEntryGate(ParkingLot parkingLot){
       return parkingLot.getRanodmEntryGate();
    }


    public Gate getRandomExitGate(ParkingLot parkingLot) {
        return parkingLot.getRandomExitGate();
    }



    public Bill exitVehicle(ParkingLot parkingLot, Ticket ticket, Gate exitGate) {
        return parkingLot.exitVehicle(ticket,exitGate);
    }
}
