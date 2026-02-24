package core.strategies;

import core.entities.Product;

public class ClothingDiscount implements BaseDiscountStrategy {
    public double applyDiscount(Product product) {
        return product.getPrice() * 0.90;
    }
}
