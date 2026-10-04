package LLD_question.Amazon_pacakge_locker.mine.AdminService;

import LLD_question.Amazon_pacakge_locker.mine.Locker;

import java.util.ArrayList;
import java.util.List;

public class AdminService {
    private static AdminService instance;

    private AdminService() {}

    public static AdminService getInstance() {
        if (instance == null) {
            instance = new AdminService();
        }
        return instance;
    }

    public List<Locker> getStaleLockers(List<Locker> lockers) {
        List<Locker> result = new ArrayList<>();
        for (Locker l : lockers) {
            if (l.isOccupied() && isStale(l)) {
                result.add(l);
            }
        }
        return result;
    }

    private boolean isStale(Locker l) {
      if(l.getAssignDate().equals("2024-06-01")){
          return true;
      }
      return false;
    }

    public void releaseStaleLockers(List<Locker> lockers) {
        for (Locker l : lockers) {
            if (l.isOccupied() && isStale(l)) {
                l.setOccupied(false);
                l.setPackage(null);
                System.out.println("Released stale locker: " + l.getLockerId());
            }
        }
    }
}
