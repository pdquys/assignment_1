package core.strategies;

import core.entities.Product;

public interface BaseDiscountStrategy {
    double applyDiscount(Product product);
}