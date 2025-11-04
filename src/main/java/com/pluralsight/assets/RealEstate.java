package com.pluralsight.assets;

public class RealEstate extends Asset {
    private double appraisedValue;

    public RealEstate(String description, double appraisedValue) {
        super(description);
        this.appraisedValue = appraisedValue;
    }

    @Override
    public double getNetWorth() {
        return appraisedValue;
    }

    @Override
    public String toString() {
        return String.format("Real Estate: %s (Worth $%.2f)",
                getDescription(), appraisedValue);
    }
}
