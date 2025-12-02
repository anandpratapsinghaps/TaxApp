package com.TaxApp;

public enum VehicleType {
    PETROL(10),
    DIESEL(11),
    CNG_LPG(12);

    private final int percentage;

    VehicleType(int percentage) {
        this.percentage = percentage;
    }

    public int getPercentage() {
        return percentage;
    }
}
