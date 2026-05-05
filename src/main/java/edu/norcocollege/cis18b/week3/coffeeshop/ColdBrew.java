package edu.norcocollege.cis18b.week3.coffeeshop;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class ColdBrew extends Beverage {

    public ColdBrew(String sku, Size size) {
        super(sku, "Cold Brew", new BigDecimal("4.00"), size);
    }

    public ColdBrew(Size size) {
        this("CB-" + size.name().toLowerCase(), size);
    }

    @Override
    public BigDecimal getPrice() {
        return super.getPrice().multiply(sizeMultiplier()).setScale(2, RoundingMode.HALF_UP);
    }
}