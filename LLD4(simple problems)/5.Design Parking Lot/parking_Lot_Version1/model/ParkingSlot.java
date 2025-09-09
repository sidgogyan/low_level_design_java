package model;

import enums.ParkingSlotStatus;
import enums.VehicleType;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class ParkingSlot extends BaseModel{
    private int slotNumber;
    private ParkingSlotStatus parkingSlotStatus;
    private VehicleType vehicleType;
    private ParkingFloor parkingFloor;
    private Vehicle vehicle;

    public ParkingSlot(ParkingFloor parkingFloor, int slotNumber, VehicleType vehicleType) {
        super();
        this.slotNumber=slotNumber;
        this.vehicleType=vehicleType;
        this.parkingSlotStatus=ParkingSlotStatus.OPEN;
        this.parkingFloor=parkingFloor;
    }

    @Override
    public String toString() {
        return "ParkingSlot{" +
                "slotNumber=" + slotNumber +
                ", parkingSlotStatus=" + parkingSlotStatus +
                ", vehicleType=" + vehicleType +
                ", parkingFloor=" + parkingFloor.getFloorNumber() +
                ", vehicle=" + vehicle +
                '}';
    }
}
