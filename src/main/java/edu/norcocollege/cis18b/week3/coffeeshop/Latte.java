package edu.norcocollege.cis18b.week3.coffeeshop;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class Latte extends Beverage {

    public Latte(String sku, Size size) {
        super(sku, "Latte", new BigDecimal("4.50"), size);
    }

    public Latte(Size size) {
        this("LT-" + size.name().toLowerCase(), size);
    }

    @Override
    public BigDecimal getPrice() {
        return super.getPrice().multiply(sizeMultiplier()).setScale(2, RoundingMode.HALF_UP);
    }
}