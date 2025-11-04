package com.pluralsight;

import com.pluralsight.assets.MutualFund;
import com.pluralsight.assets.RealEstate;
import com.pluralsight.assets.Stock;

public class PortfolioSpp {
    public static void main(String[] args) {
        Portfolio portfolio = new Portfolio();

        portfolio.addAsset(new Stock("Nvidia", 100, 411.00));
        portfolio.addAsset(new MutualFund("Vanguard 500", 200, 820.50));
        portfolio.addAsset(new RealEstate("Winter Home", 350000));

        System.out.println(portfolio);
    }
}
