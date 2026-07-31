public class Van extends Vehicle {
    private double cargoCapacity; 
    public static final double MAX_CARGO = 1500.00;

    public Van(String vehicleType, 
               String plateNum, 
               String model, 
               double baseRate, 
               boolean isAvailable, 
               double cargoCapacity) {
        super(vehicleType, plateNum, model, baseRate, isAvailable);
        this.cargoCapacity = cargoCapacity;
    }

    public double getCargoCapacity() { return cargoCapacity; }

    @Override
    public double calculateCost(int rentalDays) {
        return (getBaseRate() * rentalDays) + 500;
    }
}
