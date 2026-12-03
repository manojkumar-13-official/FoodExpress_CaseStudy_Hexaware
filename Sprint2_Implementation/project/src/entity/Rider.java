package entity;

public class Rider extends Person{
    private int riderId;
    private String vehicleType;
    private String status;
    private Order currentOrder;

    public Rider(String firstName, String lastName, int riderId, String vehicleType, String status, Order currentOrder) {
        super(firstName, lastName);
        this.riderId = riderId;
        this.vehicleType = vehicleType;
        this.status = status;
        this.currentOrder = currentOrder;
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
}
