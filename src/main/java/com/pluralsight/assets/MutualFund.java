package com.pluralsight.assets;

public class MutualFund extends Asset {
    private int shares;
    private double nav;

    public MutualFund(String description, int shares, double nav) {
        super(description);
        this.shares = shares;
        this.nav = nav;
    }

    @Override
    public double getNetWorth() {
        return shares * nav;
    }

    public String toString() {
        return String.format("Mutual Fund: %s - Shares: %d @ $%.2f NAV (Worth $%.2f)",
                getDescription(), shares, nav, getNetWorth());
    }
}
