package strategy.SlotAssignStrategy;

import model.ParkingFloor;
import model.ParkingSlot;
import model.Vehicle;

import java.util.List;
import java.util.Optional;

public interface SlotAssignStrategy {

     ParkingSlot assignSlot(Vehicle vehicle, List<ParkingFloor> parkingFloors);
}
