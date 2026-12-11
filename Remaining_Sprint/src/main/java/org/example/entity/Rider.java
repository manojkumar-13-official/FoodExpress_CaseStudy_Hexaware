package org.example.entity;

import java.time.LocalDateTime;
import java.util.Objects;

public class Rider extends Person{
    private int riderId;
    private String vehicleType;
    private String status;
    private Order currentOrder;
    private LocalDateTime availableSince;

    public Rider(String firstName, String lastName, String vehicleType, String status) {
        super(firstName, lastName);
        this.vehicleType = vehicleType;
        this.status = status;
    }

    public Rider(String firstName, String lastName, int riderId, String vehicleType, String status, Order currentOrder) {
        super(firstName, lastName);
        this.riderId = riderId;
        this.vehicleType = vehicleType;
        this.status = status;
        this.currentOrder = currentOrder;
    }

    public Rider(int riderId, String firstName, String lastName, String vehicleType, String status) {
        super(firstName, lastName);
        this.riderId = riderId;
        this.vehicleType = vehicleType;
        this.status = status;
    }

    public int getRiderId() {
        return riderId;
    }

    public void setRiderId(int riderId) {
        this.riderId = riderId;
    }

    public String getVehicleType() {
        return vehicleType;
    }

    public void setVehicleType(String vehicleType) {
        this.vehicleType = vehicleType;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Order getCurrentOrder() {
        return currentOrder;
    }

    public void setCurrentOrder(Order currentOrder) {
        this.currentOrder = currentOrder;
    }

    // Business rule: A rider with status BUSY cannot accept a new order.
    public void acceptOrder(Order order) {
        Objects.requireNonNull(order, "Order must not be null.");
        if (this.status == String.valueOf(RiderStatus.BUSY)) {
            throw new IllegalStateException("Rider with status BUSY cannot accept a new order.");
        }
        if (this.status == String.valueOf(RiderStatus.OFFLINE)) {
            throw new IllegalStateException("Offline rider cannot accept an order.");
        }
        this.currentOrder = order;
        this.status = String.valueOf(RiderStatus.BUSY);
    }

    public LocalDateTime getAvailableSince() {
        return availableSince;
    }

    public void setAvailableSince(LocalDateTime availableSince) {
        this.availableSince = availableSince;
    }

    public void completeDelivery() {
        if (this.currentOrder == null) {
            throw new IllegalStateException("Rider has no active order to complete.");
        }
        Order finishedOrder = this.currentOrder;
        this.currentOrder = null;
        this.status = String.valueOf(RiderStatus.ONLINE);
        if (finishedOrder.getStatus() != OrderStatus.DELIVERED) {
            finishedOrder.markDelivered();
        }
    }


}
