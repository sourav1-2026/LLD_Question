package LLD_question.Uber.mine;

public class Customer extends User{


    public Customer(String name, String phoneNumber, UserType userType, String location) {
        super(name, phoneNumber, userType, location);
    }

    @Override
    public void notify(String message) {
        System.out.println("Notification for Customer " + getName() + ": " + message);
        System.out.println("Find the driver details and track the ride in the app.");
    }

    public User requestRide(VehicleType vehicleType) {
        // Logic to request a ride based on the vehicle type
        System.out.println("Customer " + getName() + " requested a " + vehicleType + " ride.");
        // Return a User object representing the driver assigned to the ride
        return null; // Placeholder for actual driver assignment logic
    }

}
