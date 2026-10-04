package LLD_question.Uber.mine;

public class Rider extends User{
    private String location;
    public Rider(String name, String phoneNumber, UserType userType,String location) {
        super(name, phoneNumber, userType,location);
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    @Override
    public void notify(String message) {
        System.out.println("Notification for Rider " + getName() + ": " + message);
    }

    public User acceptRide(bookingRequest request) {
        // Logic to accept a ride based on the booking request
        System.out.println("Rider " + getName() + " accepted the ride request from " + request.getUser().getName());
        request.setRider(this);
        // Return a User object representing the customer who requested the ride
        return this; // Placeholder for actual customer assignment logic
    }

    public void CanelRide(bookingRequest request) {
        // Logic to cancel a ride based on the booking request
        System.out.println("Rider " + getName() + " canceled the ride request from " + request.getUser().getName());
    }
}
