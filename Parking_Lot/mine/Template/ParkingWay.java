package LLD_question.Parking_Lot.mine.Template;

import LLD_question.Parking_Lot.mine.ParkingService;
import LLD_question.Parking_Lot.mine.model.Parking;
import LLD_question.Parking_Lot.mine.model.ParkingSlot;
import LLD_question.Parking_Lot.mine.model.Ticket;
import LLD_question.Parking_Lot.mine.model.vehicle;

import java.util.List;

public abstract class ParkingWay {

    public abstract  ParkingSlot parkVehicle(vehicle vehicle);

    public void generateTicket(vehicle vehicle,ParkingSlot parkingSlot){
        String uuid=java.util.UUID.randomUUID().toString();
        System.out.println("Ticket generated for vehicle number: "+vehicle.getVehicleNumber()+" with ticket"+uuid);
        String startTime=java.time.LocalDateTime.now().toString();
        System.out.println("Start time for parking is "+startTime);
        String endTime=java.time.LocalDateTime.now().plusHours(2).toString();
        System.out.println("End time for parking is "+endTime);
        String vehicleNumber=vehicle.getVehicleNumber();
        System.out.println("Vehicle number is "+vehicleNumber);

        new Ticket(uuid, vehicleNumber, endTime, startTime,parkingSlot);
    }

    public void addParkingInHistory(vehicle vehicle, ParkingSlot parkingSlot){
        System.out.println("Adding the parking details in history for vehicle number "+vehicle.getVehicleNumber());
        Parking parking=new Parking(vehicle,parkingSlot,java.time.LocalDateTime.now().toString());
        ParkingService.getParkingList().add(parking);


    }
}
