package LLD_question.Parking_Lot.mine;

import LLD_question.Parking_Lot.mine.Template.ParkingWay;
import LLD_question.Parking_Lot.mine.model.*;
import LLD_question.Parking_Lot.mine.strategy.BillingStrategy;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

public class ParkingService {

    private static volatile ParkingService parkingService;
    private static ConcurrentHashMap<level, List<ParkingSlot>> parkingMap;
    private static List<Parking> parkingList=new ArrayList<>();


    private ParkingService(){
        System.out.println("Creating Parking Service");
    }


    public static ParkingService getInstance(){
        if(parkingService==null){
           synchronized (ParkingService.class){
                if(parkingService==null){
                    parkingService=new ParkingService();
                }
           }
        }
        return parkingService;
    }



    public ParkingSlot parkVehicle(vehicle vehicle, ParkingWay parkingStrategy){

        ParkingSlot parkingSlot=parkingStrategy.parkVehicle(vehicle);
        System.out.println("Parking the vehicle at ParkingSlot"+ parkingSlot.getParkingSlotId());
        return parkingSlot;

    }


    public static boolean isParkingAvailable( String parkingSlotType){
       for(level level: parkingMap.keySet()){
           List<ParkingSlot> parkingSlots=parkingMap.get(level);
           for(ParkingSlot parkingSlot: parkingSlots){
               if(parkingSlot.getParkingSlotType().equals(parkingSlotType) && !parkingSlot.isOccupied()){
                   return true;
               }
           }
       }
       return false;
    }

     public static void unParkVehicle(Ticket ticket, BillingStrategy billingStrategy){
         String parkingId=ticket.getParkingSpotId();
        // unpark the vehicle based on parking id and update the parking slot as available
         for(Parking parking: parkingList){
             if(parking.getParkingId().equals(parkingId)){
                 ParkingSlot parkingSlot=parking.getParkingSlot();
                 parkingSlot.setOccupied(false);
                 System.out.println("Unparking the vehicle number "+parking.getVehicle().getVehicleNumber()+" from parking slot "+parkingSlot.getParkingSlotId());
             }
         }
         double amount=billingStrategy.calculateBill(ticket.getStartTime(),ticket.getEndTime(),ticket.getVehicle().getType());
         System.out.println("Total amount to be paid for parking the vehicle number "+ticket.getVehicleNumber()+" is "+amount);

    }


    public static ConcurrentHashMap<level, List<ParkingSlot>> getParkingMap() {
        return parkingMap;
    }

    public static List<Parking> getParkingList() {
        return parkingList;
    }

    public static void setParkingList(List<Parking> parkingList) {
        ParkingService.parkingList = parkingList;
    }
}
