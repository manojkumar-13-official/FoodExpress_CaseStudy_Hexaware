package org.example.entity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class Customer extends Person{
    private int customerId;
    private String address;
    List<Order> orderHistory;

    public Customer() {
    }

    // This is for with auto increment for customerId
    public Customer(String firstName,String lastName,String phone,String address){
        super(firstName, lastName, phone);
        this.address = address;
        this.orderHistory = new ArrayList<>();
    }

    // This is for without auto increment for customerId
    public Customer(int customerId,String firstName,String lastName,String phone,String address){
        super(firstName, lastName, phone);
        this.customerId = customerId;
        this.address = address;
        this.orderHistory = new ArrayList<>();
    }

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    //Old Code
    /*public List<Order> getOrderHistory() {
        return orderHistory;
    }*/

    //Optimized code to manage the exceptions
    public List<Order> getOrderHistory() {
        return Collections.unmodifiableList(orderHistory);
    }

    public void setOrderHistory(List<Order> orderHistory) {
        this.orderHistory = orderHistory;
    }

    /*Old Code of initial implementation
    public void placeOrder(Order newOrder){
        orderHistory.add(newOrder);
    }*/

    //Optimized code to manage the other class or table records
    public void placeOrder(Order order) {
        Objects.requireNonNull(order, "Order must not be null.");
        if (order.getItems().isEmpty()) {
            throw new IllegalStateException("An order must contain at least one item.");
        }
        if (this.customerId != 0 && order.getCustomerId() != 0 && this.customerId != order.getCustomerId()) {
            throw new IllegalArgumentException("Order does not belong to this customer.");
        }
        order.getRestaurant().acceptOrder(order);
        order.calculateTotal();
        order.setStatus(OrderStatus.PLACED);
        orderHistory.add(order);
    }
}
