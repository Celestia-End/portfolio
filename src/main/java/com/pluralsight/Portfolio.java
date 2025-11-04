package com.pluralsight;

import com.pluralsight.assets.Asset;
import java.util.ArrayList;

public class Portfolio {
    private ArrayList<Asset> assets = new ArrayList<>();

    public void addAsset(Asset asset) {
        assets.add(asset);
    }

    public ArrayList<Asset> getAssets() {
        return assets;
    }

    public double getTotalValue() {
        double total = 0;
        for (Asset asset : assets) {
            total += asset.getNetWorth();
        }
        return total;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder("Portfolio Summary:\n");
        for (Asset asset : assets) {
            stringBuilder.append("\n");
        }
        stringBuilder.append(String.format("Total Portfolio Value: $%.2f", getTotalValue()));
        return stringBuilder.toString();
    }
}
