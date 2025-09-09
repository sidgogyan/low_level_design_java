package strategy.SlotAssignStrategy;

import enums.ParkingFloorStatus;
import enums.ParkingSlotStatus;
import exceptions.NoSlotAvaliableException;
import model.ParkingFloor;
import model.ParkingSlot;
import model.Vehicle;

import java.util.List;
import java.util.Optional;

public class RandomSlotAssignStrategy implements SlotAssignStrategy{
    @Override
    public ParkingSlot assignSlot(Vehicle vehicle, List<ParkingFloor> parkingFloors) {
        for(ParkingFloor parkingFloor:parkingFloors){
            for(ParkingSlot parkingSlot:parkingFloor.getParkingSlots()){
                if(parkingFloor.getParkingFloorStatus()== ParkingFloorStatus.OPEN && parkingSlot.getParkingSlotStatus()== ParkingSlotStatus.OPEN && parkingSlot.getVehicleType()==vehicle.getVehicleType()){
                    parkingSlot.setParkingSlotStatus(ParkingSlotStatus.CLOSE);
                    parkingSlot.setVehicle(vehicle);
                    return parkingSlot;
                }
            }

        }

        throw new NoSlotAvaliableException("Slots Are Not Avaiable");
    }
}
