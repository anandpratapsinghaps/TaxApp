package com.TaxApp;

public class Vehicle implements Taxable {
    private String registrationNo;
    private String brand;
    private int maxVelocity;
    private int seats;
    private VehicleType type;
    private double purchaseCost;
    private double tax;

    public Vehicle(String registrationNo, String brand, int maxVelocity,
                   int seats, VehicleType type, double purchaseCost) {
        this.registrationNo = registrationNo;
        this.brand = brand;
        this.maxVelocity = maxVelocity;
        this.seats = seats;
        this.type = type;
        this.purchaseCost = purchaseCost;
    }

    @Override
    public double calculateTax() {
        // From assignment:
        // Petrol:  tax = velocity + capacity + 10% of purchase cost
        // Diesel:  tax = velocity + capacity + 11% of purchase cost
        // CNG/LPG: tax = velocity + capacity + 12% of purchase cost
        int pct = type.getPercentage();
        tax = maxVelocity + seats + (purchaseCost * pct / 100.0);
        return tax;
    }

    public String getRegistrationNo() {
        return registrationNo;
    }

    public double getTax() {
        return tax;
    }

    @Override
    public String toString() {
        return String.format("%-8s %-10s %-10d %-5d %-10s %-12.2f %-10.2f",
                registrationNo, brand, maxVelocity, seats, type, purchaseCost, tax);
    }
}
