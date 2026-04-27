package LLD_question.Parking_Lot.mine.model;



public class Parking {
    private vehicle vehicle;
    private ParkingSlot parkingSlot;
    private String parkingId;

    public Parking(vehicle vehicle, ParkingSlot parkingSlot, String parkingId) {
        this.vehicle = vehicle;
        this.parkingSlot = parkingSlot;
        this.parkingId = parkingId;
    }

    public vehicle getVehicle() {
        return vehicle;
    }

    public void setVehicle(vehicle vehicle) {
        this.vehicle = vehicle;
    }

    public ParkingSlot getParkingSlot() {
        return parkingSlot;
    }

    public void setParkingSlot(ParkingSlot parkingSlot) {
        this.parkingSlot = parkingSlot;
    }

    public String getParkingId() {
        return parkingId;
    }

    public void setParkingId(String parkingId) {
        this.parkingId = parkingId;
    }
}
