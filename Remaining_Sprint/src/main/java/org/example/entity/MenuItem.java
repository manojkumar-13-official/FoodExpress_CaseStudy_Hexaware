package org.example.entity;

public class MenuItem {
    private int itemId;
    private int restaurantId;
    private String itemName;
    private double price;

    public MenuItem() {
    }

    // This constructor for without auto increment itemId;
    public MenuItem(int itemId, int restaurantId, String itemName, double price) {
        this.itemId = itemId;
        this.restaurantId = restaurantId;
        this.itemName = itemName;
        this.price = price;
    }

    // This constructor for with auto increment itemId;
    public MenuItem(int restaurantId, String itemName, double price) {
        this.restaurantId = restaurantId;
        this.itemName = itemName;
        this.price = price;
    }

    public int getItemId() {
        return itemId;
    }

    public void setItemId(int itemId) {
        this.itemId = itemId;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getRestaurantId() {
        return restaurantId;
    }

    public void setRestaurantId(int restaurantId) {
        this.restaurantId = restaurantId;
    }

    public void updatePrice(double newPrice){
        setPrice(newPrice);
    }
}
