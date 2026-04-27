package LLD_question.Parking_Lot.mine.model;



public class Ticket {
    private String TicketId;
    private String startTime;
    private String endTime;
    private String vehicleNumber;
    private String parkingSpotId;
    private vehicle vehicle;

    public String getTicketId() {
        return TicketId;
    }

    public LLD_question.Parking_Lot.mine.model.vehicle getVehicle() {
        return vehicle;
    }

    public void setVehicle(LLD_question.Parking_Lot.mine.model.vehicle vehicle) {
        this.vehicle = vehicle;
    }

    public void setTicketId(String ticketId) {
        TicketId = ticketId;
    }

    public String getStartTime() {
        return startTime;
    }

    public void setStartTime(String startTime) {
        this.startTime = startTime;
    }

    public String getEndTime() {
        return endTime;
    }

    public void setEndTime(String endTime) {
        this.endTime = endTime;
    }

    public String getVehicleNumber() {
        return vehicleNumber;
    }

    public void setVehicleNumber(String vehicleNumber) {
        this.vehicleNumber = vehicleNumber;
    }

    public String getParkingSpotId() {
        return parkingSpotId;
    }

    public void setParkingSpotId(String parkingSpotId) {
        this.parkingSpotId = parkingSpotId;
    }

    public Ticket(String ticketId, String vehicleNumber, String endTime, String startTime,ParkingSlot parkingSlot) {
        TicketId = ticketId;
        this.vehicleNumber = vehicleNumber;
        this.endTime = endTime;
        this.startTime = startTime;
        this.parkingSpotId=parkingSlot.getParkingSlotId();
    }


}
