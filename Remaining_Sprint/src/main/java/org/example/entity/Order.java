package org.example.entity;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class Order {
    private int orderId;
    private int customerId;
    private int restaurantId;
    private Integer riderId;
    private Customer customer;
    private Restaurant restaurant;
    private Rider rider;
    private LocalDateTime orderDate;
    private OrderStatus status;
    private double totalAmount;
    private final List<OrderItem> items = new ArrayList<>();
    private LocalDateTime deliveredAt;

    public Order(Customer customer, Restaurant restaurant, List<OrderItem> initialItems) {
        setCustomer(customer);
        setRestaurant(restaurant);
        if (initialItems == null || initialItems.isEmpty()) {
            throw new IllegalArgumentException("An order must contain at least one item.");
        }
        for (OrderItem item : initialItems) {
            addItem(item);
        }
        this.orderDate = LocalDateTime.now();
        this.status = OrderStatus.PLACED;
        this.totalAmount = calculateTotal();
    }

    public Order(int customerId, int restaurantId, int riderId,
                 LocalDateTime orderDate, OrderStatus status, double totalAmount) {
        setCustomerId(customerId);
        setRestaurantId(restaurantId);
        this.riderId = riderId;
        this.orderDate = orderDate != null ? orderDate : LocalDateTime.now();
        setStatus(status != null ? status : OrderStatus.PLACED);
        setTotalAmount(totalAmount);
    }

    public Order(int orderId, int customerId, int restaurantId, int riderId,
                 LocalDateTime orderDate, OrderStatus status, double totalAmount) {
        setOrderId(orderId);
        setCustomerId(customerId);
        setRestaurantId(restaurantId);
        this.riderId = riderId;
        this.orderDate = orderDate != null ? orderDate : LocalDateTime.now();
        setStatus(status != null ? status : OrderStatus.PLACED);
        setTotalAmount(totalAmount);
    }

    public int getOrderId() {
        return orderId;
    }

    public void setOrderId(int orderId) {
        if (orderId < 0) {
            throw new IllegalArgumentException("Order ID must be non-negative.");
        }
        this.orderId = orderId;
        for (OrderItem item : items) {
            item.setOrderId(orderId);
        }
    }

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        if (customerId < 0) {
            throw new IllegalArgumentException("Customer ID must be non-negative.");
        }
        this.customerId = customerId;
    }

    public int getRestaurantId() {
        return restaurantId;
    }

    public void setRestaurantId(int restaurantId) {
        if (restaurantId < 0) {
            throw new IllegalArgumentException("Restaurant ID must be non-negative.");
        }
        this.restaurantId = restaurantId;
    }

    public int getRiderId() {
        return riderId;
    }

    public void setRiderId(int riderId) {
        this.riderId = riderId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = Objects.requireNonNull(customer, "Customer must not be null.");
        if (customer.getCustomerId() != 0) {
            this.customerId = customer.getCustomerId();
        }
    }

    public Restaurant getRestaurant() {
        return restaurant;
    }

    public void setRestaurant(Restaurant restaurant) {
        this.restaurant = Objects.requireNonNull(restaurant, "Restaurant must not be null.");
        if (restaurant.getRestaurantId() != 0) {
            this.restaurantId = restaurant.getRestaurantId();
        }
    }

    public Rider getRider() {
        return rider;
    }

    public LocalDateTime getOrderDate() {
        return orderDate;
    }

    public void setOrderDate(LocalDateTime orderDate) {
        this.orderDate = Objects.requireNonNull(orderDate, "Order date must not be null.");
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = Objects.requireNonNull(status, "Order status must not be null.");
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    // Matches chk_order_amount check(totalamount >= 0)
    public void setTotalAmount(double totalAmount) {
        if (Double.isNaN(totalAmount) || Double.isInfinite(totalAmount) || totalAmount < 0) {
            throw new IllegalArgumentException("Total amount must be non-negative.");
        }
        this.totalAmount = totalAmount;
    }

    public List<OrderItem> getItems() {
        return Collections.unmodifiableList(items);
    }

    public LocalDateTime getDeliveredAt() {
        return deliveredAt;
    }

    public void setDeliveredAt(LocalDateTime deliveredAt) {
        this.deliveredAt = deliveredAt;
    }

    public void addItem(OrderItem item) {
        Objects.requireNonNull(item, "OrderItem must not be null.");
        if (this.orderId != 0 && item.getOrderId() == 0) {
            item.setOrderId(this.orderId);
        }
        items.add(item);
        if (!items.isEmpty()) {
            this.totalAmount = calculateTotal();
        }
    }

    // Business rule: An order must contain at least one item.
    public double calculateTotal() {
        if (items.isEmpty()) {
            throw new IllegalStateException("An order must contain at least one item.");
        }
        double total = 0.0;
        for (OrderItem item : items) {
            total += item.subtotal();
        }
        this.totalAmount = total;
        return total;
    }

    // Business rule: assignRider() must reject a rider who is already BUSY.
    public void assignRider(Rider rider) {
        Objects.requireNonNull(rider, "Rider must not be null.");
        if (Objects.equals(rider.getStatus(), String.valueOf(RiderStatus.BUSY))) {
            throw new IllegalStateException("Cannot assign a rider who is already BUSY.");
        }
        rider.acceptOrder(this);
        this.rider = rider;
        this.riderId = rider.getRiderId() != 0 ? rider.getRiderId() : null;
        this.status = OrderStatus.OUT_FOR_DELIVERY;
    }

    public void markDelivered() {
        this.status = OrderStatus.DELIVERED;
        if (this.rider != null && this.rider.getCurrentOrder() == this) {
            this.rider.setCurrentOrder(null);
            this.rider.setStatus(String.valueOf(RiderStatus.ONLINE));
        }
    }
}