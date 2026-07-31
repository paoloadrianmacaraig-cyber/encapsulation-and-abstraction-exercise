public abstract class Vehicle {
    private  String vehicleType;
    private String plateNum;
    private String model;
    private double baseRate;
    private boolean isAvailable;

    public Vehicle (String vehicleType, 
                    String plateNum, 
                    String model, 
                    double baseRate, 
                    boolean isAvailable) {
        this.vehicleType = vehicleType;
        this.plateNum = plateNum;
        this.model = model;
        this.baseRate = baseRate;
        this.isAvailable = isAvailable;
    }

    public String getVehicleType() { return vehicleType; }
    public String getPlateNum() { return plateNum; }
    public String getModel() { return model; }
    public double getBaseRate() { return baseRate; }
    public boolean checkAvailability() { return isAvailable; }
    public void setAvailability(boolean isAvailable) { this.isAvailable = isAvailable;}

    public abstract double calculateCost(int rentalDays);
}
