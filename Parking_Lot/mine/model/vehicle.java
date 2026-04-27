package LLD_question.Parking_Lot.mine.model;

import LLD_question.Parking_Lot.mine.VehicleType;

public class vehicle {
    private String vehicleNumber;
    private VehicleType type;

    public vehicle(String vehicleNumber, VehicleType type) {
        this.vehicleNumber = vehicleNumber;
        this.type = type;
    }

    public String getVehicleNumber() {
        return vehicleNumber;
    }

    public void setVehicleNumber(String vehicleNumber) {
        this.vehicleNumber = vehicleNumber;
    }

    public String getType() {
        return type.toString();
    }

    public void setType(VehicleType type) {
        this.type = type;
    }
}
