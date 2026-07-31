public class Car extends Vehicle {
    private int numSeats;

    public Car(String vehicleType, String plateNum, String model, double baseRate, boolean isAvailable, int numSeats) {
        super(vehicleType, plateNum, model, baseRate, isAvailable);
        this.numSeats = numSeats;
    }

    public int getNumSeats() { return numSeats; }

    @Override
    public double calculateCost(int rentalDays) {
        return getBaseRate() * rentalDays;
    }
}