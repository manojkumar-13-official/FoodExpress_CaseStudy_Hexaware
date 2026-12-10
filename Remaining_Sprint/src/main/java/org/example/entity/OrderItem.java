package org.example.entity;

public class OrderItem {

    private int orderItemId;
    private int orderId;
    private MenuItem menuItem;
    private int itemId;
    private int quantity;

    public OrderItem() {
    }

//    public OrderItem(MenuItem menuItem, int quantity) {
//        this.menuItem = menuItem;
//        this.quantity = quantity;
//    }

    public OrderItem(int orderId,int itemId, int quantity) {
        this.orderId = orderId;
        this.itemId = itemId;
        this.quantity = quantity;
    }


//    public OrderItem(int orderItemId, int orderId, MenuItem menuItem, int quantity) {
//        this.orderItemId = orderItemId;
//        this.orderId = orderId;
//        this.menuItem = menuItem;
//        this.quantity = quantity;
//    }

    public OrderItem(int orderItemId, int orderId, int itemId, int quantity) {
        this.orderItemId = orderItemId;
        this.orderId = orderId;
        this.itemId = itemId;
        this.quantity = quantity;
    }

    public int getOrderItemId() {
        return orderItemId;
    }

    public void setOrderItemId(int orderItemId) {
        this.orderItemId = orderItemId;
    }

    public int getOrderId() {
        return orderId;
    }

    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

    public MenuItem getMenuItem() {
        return menuItem;
    }

    public void setMenuItem(MenuItem menuItem) {
        this.menuItem = menuItem;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public int getItemId() {
        return itemId;
    }

    public void setItemId(int itemId) {
        this.itemId = itemId;
    }

    public double subtotal() {
        if (menuItem == null) {
            throw new IllegalStateException("MenuItem must not be null.");
        }
        return menuItem.getPrice() * quantity;
    }


}
