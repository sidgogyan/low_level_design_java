package model;

import enums.GateStatus;
import enums.GateType;
import enums.ParkingLotStatus;
import enums.VehicleType;
import exceptions.NoGateAvailableException;
import lombok.Getter;
import lombok.Setter;
import strategy.FeeCalculationStrategy.FeeCalculationStrategy;
import strategy.FeeCalculationStrategy.TimeAndVehicleTypeFeeCalulationStrategy;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Random;

@Getter
@Setter
public class ParkingLot extends BaseModel{
    private List<ParkingFloor> parkingFloors;
    private ParkingLotStatus parkingLotStatus;
    private List<Gate> gates;
    private List<VehicleType> allowedVehicleTypes;
    private String address;
    private FeeCalculationStrategy feeCalculationStrategy;

    private ParkingLot(int noOfFloors, int noOfEntryGate, int noOfExitGate, String address, Map<VehicleType, Integer> vehicleTypeSlotsMap) {
        super();

        this.parkingLotStatus=ParkingLotStatus.OPEN;
        this.address=address;
        this.feeCalculationStrategy=new TimeAndVehicleTypeFeeCalulationStrategy();

        this.allowedVehicleTypes=new ArrayList<>();
        allowedVehicleTypes.addAll(vehicleTypeSlotsMap.keySet());

        parkingFloors=new ArrayList<>();

        for(int i=0;i<noOfFloors;i++){
            parkingFloors.add(new ParkingFloor(i));
        }


        for(VehicleType key:vehicleTypeSlotsMap.keySet()){
            Random random = new Random();
            ParkingFloor floor = parkingFloors.get(random.nextInt(parkingFloors.size()));
            for(int i=0;i<vehicleTypeSlotsMap.get(key);i++){
                floor.getParkingSlots().add(new ParkingSlot(floor,i,key));
            }
        }

        gates=new ArrayList<>();

        for(int i=0;i<noOfEntryGate;i++){
            gates.add(new Gate(i, GateType.ENTRY));
        }

        for(int i=0;i<noOfExitGate;i++){
            gates.add(new Gate(i, GateType.EXIT));
        }



    }


    public static Builder getBuilder(){
        return new Builder();
    }

    public Ticket entryVehicle(Vehicle vehicle, Gate entryGate) {
        //generate a token

       Ticket ticket= vehicle.parkVehicle(parkingFloors,entryGate);
       return ticket;
    }

    public Gate getRanodmEntryGate() {
        for(int i=0;i<gates.size();i++){
            if(gates.get(i).getGateType()==GateType.ENTRY && gates.get(i).getGateStatus()== GateStatus.OPEN){
                return gates.get(i);
            }

        }
        throw new NoGateAvailableException("No Gate Available");
    }

    public Gate getRandomExitGate() {

        for(int i=0;i<gates.size();i++){
            if(gates.get(i).getGateType()==GateType.EXIT && gates.get(i).getGateStatus()== GateStatus.OPEN){
                return gates.get(i);
            }

        }
        throw new NoGateAvailableException("No Gate Available");
    }

    public Bill exitVehicle(Ticket ticket, Gate exitGate) {
        return ticket.exitVehicle(exitGate,feeCalculationStrategy);
    }


    public static class Builder{
      private int noOfFloors;
      private int noOfEntryGate;
      private int noOfExitGate;
      private String address;
      private Map<VehicleType,Integer> vehicleTypeSlotsMap;

        public Builder setNoOfFloors(int noOfFloors){
            this.noOfFloors=noOfFloors;
            return this;
        }

        public Builder setNoOfEntryGate(int noOfEntryGate){
            this.noOfEntryGate=noOfEntryGate;
            return this;
        }

        public Builder setNoOfExitGate(int noOfExitGate){
            this.noOfExitGate=noOfExitGate;
            return this;
        }

        public Builder setAddress(String address){
            this.address=address;
            return this;
        }

        public Builder setVehicleTypeSlotsMap(Map<VehicleType,Integer> vehicleTypeSlotsMap){
            this.vehicleTypeSlotsMap=vehicleTypeSlotsMap;
            return this;
        }

        public ParkingLot build(){
            //validate
            return new ParkingLot(noOfFloors,noOfEntryGate,noOfExitGate,address,vehicleTypeSlotsMap);
        }


    }


    @Override
    public String toString() {
        return "ParkingLot{" +
                "parkingFloors=" + parkingFloors +
                ", parkingLotStatus=" + parkingLotStatus +
                ", gates=" + gates +
                ", allowedVehicleTypes=" + allowedVehicleTypes +
                ", address='" + address + '\'' +
                '}';
    }
}
