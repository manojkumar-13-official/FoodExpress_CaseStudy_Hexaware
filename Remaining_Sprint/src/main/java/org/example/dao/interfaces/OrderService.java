package org.example.dao.interfaces;

import org.example.entity.Order;
import java.util.List;

public interface OrderService {

    Order getOrderById(int orderId);

    List<Order> getAllOrders();

    String addOrder(Order orderData);

    Order updateOrder(Order orderData);

    String deleteOrder(int orderId);
}
