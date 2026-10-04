package LLD_question.Uber.mine;

import LLD_question.Uber.mine.strategy.FindRiderStrategy;

import java.util.List;

public class BookingService {

    private FindRiderStrategy  findRiderStrategy;

    public FindRiderStrategy getFindRiderStrategy() {
        return findRiderStrategy;
    }

    public void setFindRiderStrategy(FindRiderStrategy findRiderStrategy) {
        this.findRiderStrategy = findRiderStrategy;
    }

    public void bookRide(bookingRequest request,List<User> driver){
        // validate the request
        // find a driver based on the location and vehicle type
        // create a booking and assign it to the driver

        List<User> drivers = findRiderStrategy.findRider(driver, request);
        for(User d:drivers){
            System.out.println("Driver found: "+d.getName());
        }
    }


}
