package LLD_question.Amazon_pacakge_locker.mine.strategy;

import LLD_question.Amazon_pacakge_locker.mine.Locker;
import LLD_question.Amazon_pacakge_locker.mine.model.Package;

public class NewLocker implements assignLockerStrategy {
    @Override
    public Locker assignLocker(Package packageId) {
        System.out.println("Assigning locker using new strategy for package: "+packageId);
        // Implement the logic to assign a locker based on the new strategy
        // For example, you can assign lockers based on package size, delivery time, or any other criteria
        // Return the assigned locker ID
        Locker locker = new Locker();
        locker.setLockerId("NewLocker456"); // Placeholder locker ID, replace with actual logic
        return locker;
    }
}
