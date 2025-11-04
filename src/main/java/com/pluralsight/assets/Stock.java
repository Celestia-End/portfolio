package com.pluralsight.assets;

public class Stock extends Asset{
    private int shares;
    private double sharePrice;

    public Stock(String description, int shares, double sharePrice) {
        super(description);
        this.shares = shares;
        this.sharePrice = sharePrice;
    }

    public int getShares() {
        return shares;
    }

    public void setShares(int shares) {
        this.shares = shares;
    }

    public double getSharePrice() {
        return sharePrice;
    }

    public void setSharePrice(double sharePrice) {
        this.sharePrice = sharePrice;
    }

    @Override
    public double getNetWorth() {
        return shares * sharePrice;
    }

    @Override
    public String toString() {
        return String.format("Stock: %s - Shares: %d @ $%.2f each (Worth $%.2f)",
                getDescription(), shares, sharePrice, getNetWorth());
    }
}
