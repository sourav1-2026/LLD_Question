package LLD_question.Parking_Lot.mine.Template;

import LLD_question.Parking_Lot.mine.VehicleType;
import LLD_question.Parking_Lot.mine.model.ParkingSlot;
import LLD_question.Parking_Lot.mine.model.vehicle;

public class ParkNeartheExist extends ParkingWay {
    @Override
    public ParkingSlot parkVehicle(vehicle vehicle) {
        // park the vehicle near the existing parked vehicle
        System.out.println("Parking the vehicle number " + vehicle.getVehicleNumber() + " near the existing parked vehicle");
        // find the parkingspt for the vehicle and park the vehicle in that parking slot
        ParkingSlot parkingSlot = new ParkingSlot("A1", VehicleType.TRUCK, true);
        System.out.println("Parking the vehicle number " + vehicle.getVehicleNumber() + " at parking slot " + parkingSlot.getParkingSlotId());
        generateTicket(vehicle, parkingSlot);
        addParkingInHistory(vehicle, parkingSlot);
        return parkingSlot;

    }
}
