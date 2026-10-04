package LLD_question.Amazon_pacakge_locker.mine.strategy;

import LLD_question.Amazon_pacakge_locker.mine.Locker;
import LLD_question.Amazon_pacakge_locker.mine.model.Package;

public interface assignLockerStrategy {
        Locker assignLocker(Package packageId);
}
