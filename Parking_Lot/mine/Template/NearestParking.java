package LLD_question.Parking_Lot.mine.Template;

import LLD_question.Parking_Lot.mine.model.ParkingSlot;
import LLD_question.Parking_Lot.mine.model.vehicle;

public class NearestParking extends ParkingWay{
    @Override
    public ParkingSlot parkVehicle(vehicle vehicle) {
        System.out.println("Parking the vehicle number " + vehicle.getVehicleNumber() + " in the nearest parking slot");
        // find the nearest parkingspt for the vehicle and park the vehicle in that parking slot
        ParkingSlot parkingSlot = new ParkingSlot("A1", null, true);
        System.out.println("Parking the vehicle number " + vehicle.getVehicleNumber() + " at parking slot " + parkingSlot.getParkingSlotId());
        generateTicket(vehicle, parkingSlot);
        addParkingInHistory(vehicle, parkingSlot);
        return parkingSlot;
    }
}
