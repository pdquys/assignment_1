package core.interfaces;

import core.entities.Order;

import java.util.List;

public interface IOrderRepository {
    void save(Order order);

    Order findById(String id);

    List<Order> findAll();
}