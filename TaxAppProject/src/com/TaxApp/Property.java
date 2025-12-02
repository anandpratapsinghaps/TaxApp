package com.TaxApp;

public class Property implements Taxable {
    private int id;
    private double builtUpArea;
    private double baseValue;
    private int ageYears;
    private boolean inCity;
    private double tax;

    public Property(int id, double builtUpArea, double baseValue, int ageYears, boolean inCity) {
        this.id = id;
        this.builtUpArea = builtUpArea;
        this.baseValue = baseValue;
        this.ageYears = ageYears;
        this.inCity = inCity;
    }

    @Override
    public double calculateTax() {
        double ageFactor = getAgeFactor(ageYears);
        if (inCity) {
            // From assignment:
            // Property tax = (built-up area × age factor × base value) + (½ × built-up area)
            tax = (builtUpArea * ageFactor * baseValue) + (0.5 * builtUpArea);
        } else {
            // Property tax = built-up area × age factor × base value
            tax = builtUpArea * ageFactor * baseValue;
        }
        return tax;
    }

    /**
     * AGE FACTOR:
     * Replace this logic with the exact mapping from your PDF if it is specified.
     */
    private double getAgeFactor(int ageYears) {
        if (ageYears <= 5) return 1.0;
        else if (ageYears <= 10) return 0.9;
        else return 0.8;
    }

    public int getId() {
        return id;
    }

    public double getTax() {
        return tax;
    }

    @Override
    public String toString() {
        return String.format("%-4d %-10.2f %-10.2f %-5d %-5s %-12.2f",
                id, builtUpArea, baseValue, ageYears, (inCity ? "Y" : "N"), tax);
    }
}
