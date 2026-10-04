package LLD_question.Amazon_pacakge_locker.mine.strategy;

import LLD_question.Amazon_pacakge_locker.mine.Locker;
import LLD_question.Amazon_pacakge_locker.mine.model.Package;

public class vipCustomerLocker implements assignLockerStrategy {
    @Override
    public Locker assignLocker(Package packageId) {
        System.out.println("Assigning locker using VIP strategy for package: "+packageId);
        // Implement the logic to assign a locker based on the VIP strategy
        // For example, you can prioritize VIP customers and assign them lockers closer to the entrance or with better accessibility
        // Return the assigned locker ID
        Locker locker = new Locker();
        locker.setLockerId("VIPLocker789"); // Placeholder locker ID, replace with actual logic
//        locker.setPackageId(packageId);
        locker.setOccupied(true);
        return locker;
    }
}
