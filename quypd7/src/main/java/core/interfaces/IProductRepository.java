package core.interfaces;

import core.entities.Product;

public interface IProductRepository {
    Product findById(String id);

    void update(Product product);
}
