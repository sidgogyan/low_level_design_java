package model;


import enums.ParkingFloorStatus;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public class ParkingFloor extends BaseModel{
    private int floorNumber;
    private List<ParkingSlot> parkingSlots;
    private ParkingFloorStatus parkingFloorStatus;


    public ParkingFloor(int floorNumber) {
        super();
        this.floorNumber=floorNumber;
        this.parkingSlots=new ArrayList<>();
        this.parkingFloorStatus=ParkingFloorStatus.OPEN;
    }

    @Override
    public String toString() {
        return "ParkingFloor{" +
                "floorNumber=" + floorNumber +
                ", parkingSlots=" + parkingSlots +
                ", parkingFloorStatus=" + parkingFloorStatus +
                '}';
    }
}
