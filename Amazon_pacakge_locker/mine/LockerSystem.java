package LLD_question.Amazon_pacakge_locker.mine;

import LLD_question.Amazon_pacakge_locker.mine.model.Package;
import LLD_question.Amazon_pacakge_locker.mine.strategy.assignLockerStrategy;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LockerSystem {

    private List<LockerCenter> lockerCenters;
    private Map<String, Locker> DeliveryPersonLockerMap;

    private static LockerSystem lockerSystem;

    public LockerSystem() {
        this.DeliveryPersonLockerMap=new HashMap<>();
    }

    public static LockerSystem getInstance() {
       if(lockerSystem==null){
          synchronized (LockerSystem.class) {
              if(lockerSystem==null){
                  lockerSystem=new LockerSystem();
              }
          }
       }
       return lockerSystem;
    }



    public List<LockerCenter> getLockerCenters() {
        return lockerCenters;
    }

    public synchronized Locker assignLockerToDelivery(assignLockerStrategy assignLockerStrategy,Package packageId, String deliveryPersonId) {
        Locker locker = assignLockerStrategy.assignLocker(packageId);
        // Assuming the locker ID is valid and corresponds to a locker in the system
        locker.setOccupied(true);
        locker.setPackage(packageId);
        locker.setAssignDate(String.valueOf(System.currentTimeMillis()));
        DeliveryPersonLockerMap.put(packageId.getPackageId(), locker);

        return locker;
    }


    public boolean releaseLocker(Locker locker) {
       locker.setOccupied(false);
       locker.setPackage( null);
        System.out.println("Locker " + locker.getLockerId() + " released.");
       return true;
    }

    public void setLockerCenters(List<LockerCenter> lockerCenters) {
        this.lockerCenters = lockerCenters;
    }

    public List<LockerCenter> getLockerCenters(List<LockerCenter> lockerCenters) {
        return lockerCenters;
    }

    public Locker getreturnLocker(Package packageId){
        return DeliveryPersonLockerMap.get(packageId.getPackageId());
    }

}
