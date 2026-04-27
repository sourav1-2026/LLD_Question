package LLD_question.Parking_Lot.mine.model;

import LLD_question.Parking_Lot.mine.VehicleType;

public class ParkingSlot {
    private String parkingSlotId;
    private VehicleType parkingSlotType;
    private boolean isOccupied;

    public String getParkingSlotId() {
        return parkingSlotId;
    }

    public void setParkingSlotId(String parkingSlotId) {
        this.parkingSlotId = parkingSlotId;
    }

    public String getParkingSlotType() {
        return parkingSlotType.toString();
    }

    public void setParkingSlotType(VehicleType parkingSlotType) {
        this.parkingSlotType = parkingSlotType;
    }

    public boolean isOccupied() {
        return isOccupied;
    }

    public void setOccupied(boolean occupied) {
        isOccupied = occupied;
    }

    public ParkingSlot(String parkingSlotId, VehicleType parkingSlotType, boolean isOccupied) {
        this.parkingSlotId = parkingSlotId;
        this.parkingSlotType = parkingSlotType;
        this.isOccupied = isOccupied;
    }
}
