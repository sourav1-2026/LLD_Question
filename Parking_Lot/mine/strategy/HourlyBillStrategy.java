package LLD_question.Parking_Lot.mine.strategy;

public class HourlyBillStrategy implements BillingStrategy{
    @Override
    public double calculateBill(String startTime, String endTime, String vehicleType) {
        System.out.println("Calculating bill using HourlyBillStrategy");
        // Implement the logic to calculate the bill based on hourly rates
        // For example, you can parse the startTime and endTime to calculate the total hours and then multiply it by the hourly rate for the given vehicle type

        // we will get this when the system is getting up and save this in cache and use it here to calculate the bill
        double hourlyRate = getHourlyRate(vehicleType);
        double totalHours = calculateTotalHours(startTime, endTime);
        return hourlyRate * totalHours;
    }

    private double calculateTotalHours(String startTime, String endTime) {
        // Implement logic to calculate total hours based on startTime and endTime
        // This is a placeholder implementation, you can use a date-time library to parse the time and calculate the difference in hours
        return 2.0; // Assuming 2 hours for demonstration purposes
    }

    private double getHourlyRate(String vehicleType) {
        // Implement logic to return hourly rate based on vehicle type
        switch (vehicleType) {
            case "Car":
                return 10.0;
            case "Bike":
                return 5.0;
            case "Truck":
                return 15.0;
            default:
                return 0.0;
        }
    }



}
