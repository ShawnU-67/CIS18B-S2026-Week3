package edu.norcocollege.cis18b.week3.coffeeshop;

import java.math.BigDecimal;

public class ColdBrew extends Beverage {

    public ColdBrew(String sku, Size size) {
        super(sku, "Cold Brew", new BigDecimal("4.00"), size);
    }

    @Override
    public BigDecimal getPrice() {
        return super.getPrice().multiply(sizeMultiplier());
    }
}