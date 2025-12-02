package com.TaxApp;

import java.util.*;
import java.util.function.DoublePredicate;
import java.util.function.IntPredicate;

public class TaxApp {

    private Scanner sc = new Scanner(System.in);
    private List<Property> properties = new ArrayList<>();
    private List<Vehicle> vehicles = new ArrayList<>();

    public static void main(String[] args) {
        new TaxApp().start();
    }

    private void start() {
        if (!login()) {
            System.out.println("Invalid credentials. Exiting...");
            return;
        }
        showWelcomeScreen();
        mainMenu();
        System.out.println("THANKS VISIT AGAIN.");
    }

    // ---------------- LOGIN & WELCOME ----------------

    private boolean login() {
        System.out.println("+--------------------------------------+");
        System.out.println("|      WELCOME TO TAX CALCULATION APP |");
        System.out.println("+--------------------------------------+");
        System.out.println("PLEASE LOGIN TO CONTINUE");
        System.out.print("USERNAME - ");
        String user = sc.nextLine();
        System.out.print("PASSWORD - ");
        String pass = sc.nextLine();
        return "admin".equalsIgnoreCase(user) && "admin123".equals(pass);
    }

    private void showWelcomeScreen() {
        System.out.println();
        System.out.println("Developer  : <YOUR NAME HERE>");
        System.out.println("Course     : Core Java");
        System.out.println("Application: Property & Vehicle Tax Calculation");
        System.out.println();
    }

    // ---------------- MAIN MENU ----------------

    private void mainMenu() {
        int choice;
        do {
            System.out.println();
            System.out.println("1. PROPERTY TAX");
            System.out.println("2. VEHICLE TAX");
            System.out.println("3. TOTAL");
            System.out.println("4. EXIT");
            choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1 -> propertyMenu();
                case 2 -> vehicleMenu();
                case 3 -> totalMenu();
                case 4 -> System.out.println("Exiting...");
                default -> System.out.println("Invalid choice.");
            }
        } while (choice != 4);
    }

    // ---------------- PROPERTY MENU ----------------

    private void propertyMenu() {
        int choice;
        do {
            System.out.println();
            System.out.println("Task 2: Property tax");
            System.out.println("1. ADD PROPERTY DETAILS");
            System.out.println("2. CALCULATE PROPERTY TAX");
            System.out.println("3. DISPLAY ALL PROPERTIES");
            System.out.println("4. BACK TO MAIN MENU");
            choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1 -> addPropertyDetails();
                case 2 -> calculatePropertyTax();
                case 3 -> displayAllProperties();
                case 4 -> System.out.println("Back to main menu...");
                default -> System.out.println("Invalid choice.");
            }
        } while (choice != 4);
    }

    private void addPropertyDetails() {
        System.out.println();
        System.out.println("ENTER THE PROPERTY DETAILS - ");

        int id = properties.size() + 1;

        double baseValue = readDouble(
                "ENTER THE BASE VALUE OF LAND : ",
                v -> v > 0);

        double builtUp = readDouble(
                "ENTER THE BUILT-UP AREA OF LAND : ",
                v -> v > 0);

        int age = readInt(
                "ENTER THE AGE OF LAND IN YEARS : ",
                v -> v > 0);

        char cityAns = readChar("IS THE LAND LOCATED IN CITY?(Y: YES, N: NO) - ");
        boolean inCity = (cityAns == 'Y' || cityAns == 'y');

        Property p = new Property(id, builtUp, baseValue, age, inCity);
        properties.add(p);
        System.out.println("Property added with ID: " + id);
    }

    private void calculatePropertyTax() {
        if (properties.isEmpty()) {
            System.out.println("No property details present.");
            return;
        }

        // Sort by ID before showing (sorting requirement)
        List<Property> sorted = new ArrayList<>(properties);
        sorted.sort(Comparator.comparingInt(Property::getId));

        displayPropertiesTable(sorted);

        int id = readInt("ENTER THE PROPERTY ID TO CALCULATE THE TAX : ");
        // SEARCH using stream/filter (search requirement)
        Property p = properties.stream()
                .filter(prop -> prop.getId() == id)
                .findFirst()
                .orElse(null);

        if (p == null) {
            System.out.println("Invalid property ID.");
            return;
        }

        double tax = p.calculateTax();
        System.out.println("PROPERTY TAX FOR PROPERTY ID " + id +
                " IS " + String.format("%.2f", tax));
    }

    private void displayAllProperties() {
        if (properties.isEmpty()) {
            System.out.println("No properties to display.");
            return;
        }

        // SORTING: by tax in descending order for display
        List<Property> sorted = new ArrayList<>(properties);
        sorted.sort(Comparator.comparingDouble(Property::getTax).reversed());

        displayPropertiesTable(sorted);
    }

    private void displayPropertiesTable(List<Property> list) {
        System.out.println();
        System.out.println("+-------------------------------------------------------------+");
        System.out.printf("| %-3s %-10s %-10s %-5s %-5s %-12s |%n",
                "ID", "BUILT-UP", "BASE PRICE", "AGE", "CITY", "PROPERTY TAX");
        System.out.println("+-------------------------------------------------------------+");
        for (Property p : list) {
            System.out.println("  " + p);
        }
        System.out.println("+-------------------------------------------------------------+");
    }

    // ---------------- VEHICLE MENU ----------------

    private void vehicleMenu() {
        int choice;
        do {
            System.out.println();
            System.out.println("Task 6: Vehicle tax");
            System.out.println("1. ADD VEHICLE DETAILS");
            System.out.println("2. CALCULATE VEHICLE TAX");
            System.out.println("3. DISPLAY ALL VEHICLES");
            System.out.println("4. BACK TO MAIN MENU");
            choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1 -> addVehicleDetails();
                case 2 -> calculateVehicleTax();
                case 3 -> displayAllVehicles();
                case 4 -> System.out.println("Back to main menu...");
                default -> System.out.println("Invalid choice.");
            }
        } while (choice != 4);
    }

    private void addVehicleDetails() {
        System.out.println();
        System.out.println("ENTER THE VEHICLE DETAILS - ");

        String reg;
        while (true) {
            reg = readString("ENTER THE VEHICLE REGISTRATION NUMBER (4 DIGITS) : ");
            if (reg.matches("[0-9]{4}") && !reg.equals("0000")) break;
            System.out.println("Invalid registration number. Try again.");
        }

        String brand = readString("ENTER BRAND OF THE VEHICLE : ");

        int velocity = readInt(
                "ENTER THE MAXIMUM VELOCITY OF THE VEHICLE(KMPH) : ",
                v -> v >= 120 && v <= 300);

        int seats = readInt(
                "ENTER CAPACITY(NUMBER OF SEATS) OF THE VEHICLE : ",
                v -> v >= 2 && v <= 50);

        System.out.println("CHOOSE THE TYPE OF THE VEHICLE -");
        System.out.println("1. PETROL DRIVEN");
        System.out.println("2. DIESEL DRIVEN");
        System.out.println("3. CNG/LPG DRIVEN");
        int t = readInt("Enter option: ", v -> v >= 1 && v <= 3);
        VehicleType type = switch (t) {
            case 1 -> VehicleType.PETROL;
            case 2 -> VehicleType.DIESEL;
            default -> VehicleType.CNG_LPG;
        };

        double cost = readDouble(
                "ENTER THE PURCHASE COST OF THE VEHICLE : ",
                v -> v >= 50000 && v <= 1000000);

        Vehicle v = new Vehicle(reg, brand, velocity, seats, type, cost);
        vehicles.add(v);
        System.out.println("Vehicle added: " + reg);
    }

    private void calculateVehicleTax() {
        if (vehicles.isEmpty()) {
            System.out.println("No vehicle details present.");
            return;
        }

        // sort by registration no. before display
        List<Vehicle> sorted = new ArrayList<>(vehicles);
        sorted.sort(Comparator.comparing(Vehicle::getRegistrationNo));
        displayVehiclesTable(sorted);

        String reg = readString("ENTER THE REGISTRATION NO OF VEHICLE TO CALCULATE THE TAX : ");

        // SEARCH using stream/filter
        Vehicle v = vehicles.stream()
                .filter(veh -> veh.getRegistrationNo().equals(reg))
                .findFirst()
                .orElse(null);

        if (v == null) {
            System.out.println("Invalid registration number.");
            return;
        }
        double tax = v.calculateTax();
        System.out.println("VEHICLE TAX FOR REGISTRATION NO " + reg +
                " IS " + String.format("%.2f", tax));
    }

    private void displayAllVehicles() {
        if (vehicles.isEmpty()) {
            System.out.println("No vehicles to display.");
            return;
        }

        // Sorting: by tax descending
        List<Vehicle> sorted = new ArrayList<>(vehicles);
        sorted.sort(Comparator.comparingDouble(Vehicle::getTax).reversed());

        displayVehiclesTable(sorted);
    }

    private void displayVehiclesTable(List<Vehicle> list) {
        System.out.println();
        System.out.println("+---------------------------------------------------------------------+");
        System.out.printf("| %-8s %-10s %-10s %-5s %-10s %-12s %-10s |%n",
                "REG NO", "BRAND", "MAX VEL", "SEATS", "TYPE", "PURCHASE", "VEHICLE TAX");
        System.out.println("+---------------------------------------------------------------------+");
        for (Vehicle v : list) {
            System.out.println("  " + v);
        }
        System.out.println("+---------------------------------------------------------------------+");
    }

    // ---------------- TOTAL MENU ----------------

    private void totalMenu() {
        double totalPropertyTax = properties.stream()
                .mapToDouble(Property::getTax)
                .sum();
        double totalVehicleTax = vehicles.stream()
                .mapToDouble(Vehicle::getTax)
                .sum();

        int propertyCount = (int) properties.stream()
                .filter(p -> p.getTax() > 0)
                .count();
        int vehicleCount = (int) vehicles.stream()
                .filter(v -> v.getTax() > 0)
                .count();

        System.out.println();
        System.out.println("Task 10: Total");
        System.out.println("+-------------------------------------------+");
        System.out.println("| SR. NO.  PARTICULAR   QUANTITY     TAX    |");
        System.out.println("+-------------------------------------------+");
        System.out.printf("| 1       PROPERTIES   %-4d     %-10.2f%n",
                propertyCount, totalPropertyTax);
        System.out.printf("| 2       VEHICLES     %-4d     %-10.2f%n",
                vehicleCount, totalVehicleTax);
        System.out.println("+-------------------------------------------+");
        System.out.printf("| TOTAL                %-4d     %-10.2f%n",
                (propertyCount + vehicleCount), (totalPropertyTax + totalVehicleTax));
        System.out.println("+-------------------------------------------+");
    }

    // ---------------- INPUT HELPERS & VALIDATION ----------------

    private int readInt(String msg) {
        return readInt(msg, v -> true);
    }

    private int readInt(String msg, IntPredicate validator) {
        int val;
        while (true) {
            try {
                System.out.print(msg);
                val = Integer.parseInt(sc.nextLine());
                if (!validator.test(val)) {
                    System.out.println("Invalid value. Try again.");
                    continue;
                }
                return val;
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid integer.");
            }
        }
    }

    private double readDouble(String msg, DoublePredicate validator) {
        double val;
        while (true) {
            try {
                System.out.print(msg);
                val = Double.parseDouble(sc.nextLine());
                if (!validator.test(val)) {
                    System.out.println("Invalid value. Try again.");
                    continue;
                }
                return val;
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    private char readChar(String msg) {
        System.out.print(msg);
        String s = sc.nextLine();
        return s.isEmpty() ? 'N' : s.charAt(0);
    }

    private String readString(String msg) {
        System.out.print(msg);
        return sc.nextLine();
    }
}
