package core.strategies;

import core.entities.Product;

public class NoDiscount implements BaseDiscountStrategy {
    public double applyDiscount(Product product) {
        return product.getPrice();
    }
}
