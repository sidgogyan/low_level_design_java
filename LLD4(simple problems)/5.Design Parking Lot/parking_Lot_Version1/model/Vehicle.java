package model;

import enums.VehicleType;
import factories.SlotAssignStrategyFactory;
import lombok.Getter;
import lombok.Setter;
import strategy.SlotAssignStrategy.SlotAssignStrategy;

import java.util.List;

@Getter
@Setter
public class Vehicle extends BaseModel{
    private String vehicleNumber;
    private String vechicleOwner;
    private VehicleType vehicleType;

    public Vehicle(String vehicleNumber, String vechicleOwner, VehicleType vehicleType) {
        super();
        this.vehicleNumber = vehicleNumber;
        this.vechicleOwner = vechicleOwner;
        this.vehicleType = vehicleType;
    }


    public Ticket parkVehicle(List<ParkingFloor> parkingFloors, Gate entryGate) {
        SlotAssignStrategy slotAssignStrategy= SlotAssignStrategyFactory.getSlotAssignStrategy("random");
        ParkingSlot parkingSlot= slotAssignStrategy.assignSlot(this,parkingFloors);
        Ticket ticket=new Ticket(this,parkingSlot,entryGate);
        return ticket;

    }

    @Override
    public String toString() {
        return "Vehicle{" +
                "vehicleNumber='" + vehicleNumber + '\'' +
                ", vechicleOwner='" + vechicleOwner + '\'' +
                ", vehicleType=" + vehicleType +
                '}';
    }
}
