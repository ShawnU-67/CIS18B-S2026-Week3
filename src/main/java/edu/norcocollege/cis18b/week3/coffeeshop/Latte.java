package edu.norcocollege.cis18b.week3.coffeeshop;

import java.math.BigDecimal;

public class Latte extends Beverage {

    public Latte(String sku, Size size) {
        super(sku, "Latte", new BigDecimal("4.50"), size);
    }

    @Override
    public BigDecimal getPrice() {
        return super.getPrice().multiply(sizeMultiplier());
    }
}