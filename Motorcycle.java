public class Motorcycle extends Vehicle {
    private int engineDisplacement;
 
    public Motorcycle(String vehicleType, 
                      String plateNum, 
                      String model, 
                      double baseRate, 
                      boolean isAvailable, 
                      int engineDisplacement) {
        super(vehicleType, plateNum, model, baseRate, isAvailable);
        this.engineDisplacement = engineDisplacement;
    }

    public int getEngineDisplacement() { return engineDisplacement; }

    @Override
    public double calculateCost(int rentalDays) {
        return getBaseRate() * rentalDays;
    }
    
}
