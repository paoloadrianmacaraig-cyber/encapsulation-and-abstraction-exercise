import java.util.Scanner;

public class VehicleRentalSystem {    
    public static void main(String[]args) {
        Scanner sc = new Scanner(System.in);
        boolean isRunning = true;
        java.util.ArrayList<Vehicle> vehicles = new java.util.ArrayList<>();

        System.out.println("=====================");
        System.out.println("Vehicle Rental System");
        System.out.println("=====================");

        while (isRunning) {
            System.out.println("\n1 - Add Vehicle");
            System.out.println("2 - View All Vehicles");
            System.out.println("3 - Rent a Vehicle");
            System.out.println("4 - Return a Vehicle");
            System.out.println("5 - Exit\n");

            String choice = validChoice(sc, "Enter your choice (1-5): ", isRunning);

            switch (choice) {
                case "1":
                    String vehicleType = validVehicleType(sc, "Select vehicle type (Car, Motorcycle, Van): ", isRunning);
                    String plateNum = validPlateNum(sc, "Enter the vehicle's plate number: ", vehicleType, vehicles, isRunning);
                    String model = validModel(sc, "Enter the vehicle's model: ", isRunning);
                    double baseRate = validBaseRate(sc, "Enter the vehicle's base rate: ", isRunning);

                    int extraField = 0;
                    double extraFieldDouble = 0.0;
                    switch (vehicleType) {
                        case "Car":
                            extraField = validInt(sc, "Enter the number of seats: ", isRunning, 8);
                            break;
                        case "Motorcycle":
                            extraField = validInt(sc, "Enter the engine capacity (cc): ", isRunning, 2500);
                            break;
                        case "Van":
                            extraFieldDouble = validDouble(sc, "Enter the cargo capacity (kg): ", isRunning, 1500);
                            break;
                    }
                    
                    Vehicle vehicle;
                    switch (vehicleType) {
                        case "Car":
                            vehicle = new Car(vehicleType, plateNum, model, baseRate, true, extraField);
                            break;

                        case "Motorcycle":
                            vehicle = new Motorcycle(vehicleType, plateNum, model, baseRate, true, extraField);
                            break;

                        case "Van":
                            vehicle = new Van(vehicleType, plateNum, model, baseRate, true, extraFieldDouble);
                            break;

                        default:
                            continue;
                    }
                    
                    vehicles.add(vehicle);
                    System.out.println("(Vehicle added successfully!)");
                    break;

                case "2":
                    if (vehicles.isEmpty()) {
                        System.out.println("(The list of vehicles is empty.)");
                        }
                    else {
                        System.out.printf("%-15s %-15s %-15s %-15s %-15s %-15s\n", "Vehicle Type", "Plate #", "Model", "Base Rate", "Status", "Details");
                        System.out.println("----------------------------------------------------------------------------------------------");

                        for (Vehicle v : vehicles) {
                            System.out.printf("%-15s %-15s %-15s %-15.2f %-15s", v.getVehicleType(), v.getPlateNum(), v.getModel(), v.getBaseRate(), v.checkAvailability() ? "Available" : "Rented");
                            

                            if (v instanceof Car) {
                                Car c = (Car) v;
                                System.out.printf("%-18s\n", c.getNumSeats() + " seats");
                                }
                            else if (v instanceof Motorcycle) {
                                Motorcycle m = (Motorcycle) v;
                                System.out.printf("%-18s\n", m.getEngineDisplacement() + " cc");
                                }
                            else if (v instanceof Van) {
                                Van vn = (Van) v;
                                System.out.printf("%-18s\n", vn.getCargoCapacity() + " kg");
                                }
                            }
                        }
                    
                    break;

                case "3":
                    System.out.print("Enter a plate number to rent a vehicle: ");
                    String rentPlateNum = sc.nextLine().trim().toUpperCase();

                    Vehicle vehicleFound = null;
                    for (Vehicle v : vehicles) {
                        if (v.getPlateNum().equals(rentPlateNum)) {
                            vehicleFound = v;
                            break;
                        }
                    }

                    if (vehicleFound == null) {
                        System.out.println("(Vehicle not found!)");
                    }
                    else if (!vehicleFound.checkAvailability()) {
                        System.out.println("(Vehicle not available!)");
                    }
                    else {
                        int rentalDays = validInt(sc, "Enter the number of days to rent: ", isRunning, 30);
                        double totalCost = vehicleFound.calculateCost(rentalDays);
                        System.out.printf("(Rate: Php%,.2f x %d days%s = Php%,.2f)\n",vehicleFound.getBaseRate(), rentalDays, vehicleFound.getVehicleType().equals("Van") ? " + Php500.00" : "", totalCost);
                        boolean confirmed = validConfirm(sc, "Confirm rental? (Y/N): ", isRunning);

                        if (confirmed) {
                            vehicleFound.setAvailability(false);
                            System.out.println("(Payment successful. Vehicle rented!)");
                        }
                        else {
                            System.out.println("(Rental cancelled.)");
                        }
                    }

                    break;

                case "4":
                    System.out.print("Enter a plate number to return a vehicle: ");
                    String returnPlateNum = sc.nextLine().trim().toUpperCase();

                    vehicleFound = null;
                        for (Vehicle v : vehicles) {
                            if (v.getPlateNum().equals(returnPlateNum)) {
                                vehicleFound = v;
                                break;
                            }
                        }

                        if (vehicleFound == null) {
                            System.out.println("(Vehicle not found!)");
                        }
                        else if (vehicleFound.checkAvailability()) {
                            System.out.println("(Vehicle was not rented.)");
                        }
                        else {
                            vehicleFound.setAvailability(true);
                            System.out.println("(Vehicle returned successfully!)");
                        }

                    break;

                case "5":
                    System.out.println("(Exiting the Vehicle Rental System. Goodbye!)");
                    isRunning = false;
                    break;
                default:
                    System.out.println("(Invalid choice. Please try again.)");
                    continue;
            }
        }
    }

    public static String validChoice(Scanner sc, String prompt, boolean isRunning) {
        String input = "";

        while (isRunning) {
            System.out.print(prompt);
            input = sc.nextLine().trim();

            if (!input.matches("[1-5]")) {
                System.out.println("(Invalid choice. Please enter only 1-5)\n");
                continue;
            }
            else {
                isRunning = false;
                }
            }  
            return input;
    }

    public static String validVehicleType(Scanner sc, String prompt, boolean isRunning) {
        String input;
        String type = "";

        while (isRunning) {
            System.out.print(prompt);
            input = sc.nextLine().trim().toUpperCase();

            if (input.isEmpty()) {
                System.out.println("(Please enter a valid input. Input must be 'Car', 'Motorcycle', or 'Van'.)");
                continue;
            }

            switch (input) {
                case "CAR":
                    type = "Car";
                    isRunning = false;
                    break;

                case "MOTORCYCLE":
                    type = "Motorcycle";
                    isRunning = false;
                    break;

                case "VAN":
                    type = "Van";
                    isRunning = false;
                    break;

                default:
                    System.out.println("(Please enter a valid input. Input must be 'Car', 'Motorcycle', or 'Van'.)\n");
                    continue;
            }

            
        }
        return type;
    }

    public static String validPlateNum(Scanner sc, String prompt, String vehicleType, java.util.ArrayList<Vehicle> vehicles, boolean isRunning) {
        String input = "";
        String carVanPlateNum = "^[A-Z]{3}\\d{3,4}$"; // ABC123 or ABC1234
        String motorcyclePlateNum =
        "^(?:"
        + "\\d{3}[A-Z]{3}"          // 123ABC
        + "|[A-Z]\\d{3}[A-Z]{2}"    // A123BC
        + "|[A-Z]{2}\\d{3}[A-Z]"    // AB123C
        + "|\\d[A-Z]{3}\\d{2}"      // 1ABC23
        + "|[A-Z]\\d{4}[A-Z]"       // A1234C
        + "|[A-Z]\\d[A-Z]\\d{3}"    // A1C234
        + "|[A-Z]\\d{2}[A-Z]\\d{2}" // A12C34
        + ")$";

        while (isRunning) {
            System.out.print(prompt);
            input = sc.nextLine().trim().toUpperCase();

            boolean duplicate = false;
            for (Vehicle v : vehicles) {
                if (v.getPlateNum().equals(input)) {
                    System.out.println("(This plate number is already registered.)\n");
                    duplicate = true;
                    break;
                }
            }

            if (duplicate) {
                continue;
            }
            
            if(vehicleType.equals("Car") || vehicleType.equals("Van")) {
                if (!input.matches(carVanPlateNum) || input.isEmpty()) {
                    System.out.println("(Please enter a valid plate number. Format: ABC123 or ABC1234.)\n");
                    continue;
                }
                else {
                    isRunning = false;
                }
            } 
            if (vehicleType.equals("Motorcycle")) {
                if (!input.matches(motorcyclePlateNum) || input.isEmpty()) {
                    System.out.println("(Please enter a valid plate number" +
                    "Formats: 123ABC, A123BC, AB123C, 1ABC23, A1234C, A1C234, or A12C34.)\n");
                    continue;
                }
                else {
                    isRunning = false;
                }
            }
        }
        return input;
    }

    public static String validModel(Scanner sc, String prompt, boolean isRunning) {
        String input = "";

        while (isRunning) {

            System.out.print(prompt);
            input = sc.nextLine().trim();

            if (input.isEmpty() ) {
                System.out.println("(Please enter a valid model.)\n");
                continue;
            }
            else {
                isRunning = false;
            }
        }
        return input;
    }

    public static double validBaseRate(Scanner sc, String prompt, boolean isRunning) {
        String input = "";
        double result = 0.0;

        while (isRunning) {
            System.out.print(prompt);
            input = sc.nextLine().trim();
            
            if (!input.matches("^(0|[1-9]\\d*)(\\.\\d+)?$")) {
                System.out.println("(Invalid input. Please enter a valid base rate.)\n");
                continue;
            }

            result = Double.parseDouble(input);
            

            if (result <= 0) {
                System.out.println("(Invalid input. Please enter a valid base rate.)\n");
                continue;
            }
            else {
                isRunning = false;
            }
        }
        return result;
    }
    
    public static int validInt(Scanner sc, String prompt, boolean isRunning, int max) {
    String input = "";
    int result = 0;

    while (isRunning) {
        System.out.print(prompt);
        input = sc.nextLine().trim();

            if (!input.matches("^(0|[1-9]\\d*)$")) {
                System.out.println("(Invalid input. Please enter a valid positive integer.)\n");
                continue;
            }

        result = Integer.parseInt(input);

            if (result <= 0 || result > max) {
                System.out.println("(Invalid input. Please enter a value between 1 and " + max + ".)\n");
                continue;
            }
            else {
                isRunning = false;
            }
        }
        return result;
    }

    public static double validDouble(Scanner sc, String prompt, boolean isRunning, double max) {
        String input = "";
        double result = 0.0;

        while (isRunning) {
            System.out.print(prompt);
            input = sc.nextLine().trim();

            if (!input.matches("^(0|[1-9]\\d*)(\\.\\d+)?$")) {
                System.out.println("(Invalid input. Please enter a valid positive number.)\n");
                continue;
            }

            result = Double.parseDouble(input);

            if (result <= 0 || result > max) {
                System.out.println("(Invalid input. Please enter a value between 1 and " + max + ".)\n");
                continue;
            }
            else {
                isRunning = false;
            }
        }
        return result;
        }

    public static boolean validConfirm(Scanner sc, String prompt, boolean isRunning) {
        String input = "";
        boolean result = false;

        while (isRunning) {
            System.out.print(prompt);
            input = sc.nextLine().trim().toUpperCase();

            if (input.equals("Y")) {
                result = true;
                isRunning = false;
            }
            else if (input.equals("N")) {
                result = false;
                isRunning = false;
            }
            else {
                System.out.println("(Invalid input. Please enter Y or N.)\n");
            }
        }
        return result;
    }   
}