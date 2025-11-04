package com.pluralsight.assets;

public abstract class Asset {
    private String description;

    public Asset(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public abstract double getNetWorth();
}
