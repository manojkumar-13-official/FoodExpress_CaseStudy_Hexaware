package entity;

import java.util.ArrayList;
import java.util.List;

public class Customer extends Person{
    private int customerId;
    private String address;
    List<Order> orderHistory;

    // This is for with auto increment for customerId
    public Customer(String firstName,String lastName,String phoneNumber,String address){
        super(firstName, lastName, phoneNumber);
        this.address = address;
        this.orderHistory = new ArrayList<>();
    }

    // This is for without auto increment for customerId
    public Customer(int customerId,String firstName,String lastName,String phoneNumber,String address){
        super(firstName, lastName, phoneNumber);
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

    public List<Order> getOrderHistory() {
        return orderHistory;
    }

    public void setOrderHistory(List<Order> orderHistory) {
        this.orderHistory = orderHistory;
    }

    public void placeOrder(Order newOrder){
        orderHistory.add(newOrder);
    }
}
