package LLD_question.Parking_Lot.mine;


import LLD_question.Parking_Lot.mine.Template.NearestParking;
import LLD_question.Parking_Lot.mine.Template.ParkNeartheExist;
import LLD_question.Parking_Lot.mine.Template.ParkingWay;
import LLD_question.Parking_Lot.mine.model.ParkingSlot;
import LLD_question.Parking_Lot.mine.model.vehicle;


public class client {

    public static void main(String[] args) {
        ParkingService parkingService = ParkingService.getInstance();
        // There are different parking way like park near the existing parked vehicle, park in the nearest parking slot, park in the farthest parking slot etc.
        ParkingWay parkingWay = new ParkNeartheExist();
        vehicle vehicle = new vehicle("KA-01-HH-1234", VehicleType.CAR);
        ParkingSlot parkingSlot=parkingService.parkVehicle(vehicle, parkingWay);
        System.out.println("Vehicle number "+vehicle.getVehicleNumber()+" is parked at parking slot "+parkingSlot.getParkingSlotId());


        vehicle vehicle1=new vehicle("KA-01-HH-1234", VehicleType.CAR);
        ParkingWay parkingWay1 = new NearestParking();
        ParkingSlot parkingSlot1=parkingService.parkVehicle(vehicle1, parkingWay1);
        System.out.println("Vehicle number "+vehicle1.getVehicleNumber()+" is parked at parking slot "+parkingSlot1.getParkingSlotId());





    }
}
