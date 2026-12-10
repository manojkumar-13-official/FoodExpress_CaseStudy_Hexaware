package org.example.entity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class Restaurant {
    private int restaurantId;
    private String name;
    private String cuisine;
    private String city;
    private final List<MenuItem> menu = new ArrayList<>();
    private int capacityPerHour;
    private int currentQueueSize;

    public Restaurant(String name, String cuisine, String city, int capacityPerHour) {
        setName(name);
        setCuisine(cuisine);
        setCity(city);
        setCapacityPerHour(capacityPerHour);
        setCurrentQueueSize(0);
    }

    public Restaurant(int restaurantId,String name, String cuisine, String city, int capacityPerHour) {
        setRestaurantId(restaurantId);
        setName(name);
        setCuisine(cuisine);
        setCity(city);
        setCapacityPerHour(capacityPerHour);
        setCurrentQueueSize(0);
    }


    public Restaurant(int restaurantId, String name, String cuisine, String city,
                      int capacityPerHour, int currentQueueSize) {
        setRestaurantId(restaurantId);
        setName(name);
        setCuisine(cuisine);
        setCity(city);
        setCapacityPerHour(capacityPerHour);
        setCurrentQueueSize(currentQueueSize);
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

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Restaurant name must not be blank.");
        }
        this.name = name.trim();
    }

    public String getCuisine() {
        return cuisine;
    }

    public void setCuisine(String cuisine) {
        if (cuisine == null || cuisine.isBlank()) {
            throw new IllegalArgumentException("Cuisine must not be blank.");
        }
        this.cuisine = cuisine.trim();
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        if (city == null || city.isBlank()) {
            throw new IllegalArgumentException("City must not be blank.");
        }
        this.city = city.trim();
    }

    public List<MenuItem> getMenu() {
        return Collections.unmodifiableList(menu);
    }

    public void addMenuItem(MenuItem item) {
        Objects.requireNonNull(item, "MenuItem must not be null.");
        if (this.restaurantId != 0 && item.getRestaurantId() == 0) {
            item.setRestaurantId(this.restaurantId);
        }
        menu.add(item);
    }

    public int getCapacityPerHour() {
        return capacityPerHour;
    }

    // Matches chk_restaurant_capacity check(capacityperhour > 0)
    public void setCapacityPerHour(int capacityPerHour) {
        if (capacityPerHour <= 0) {
            throw new IllegalArgumentException("Capacity per hour must be greater than zero.");
        }
        this.capacityPerHour = capacityPerHour;
        if (this.currentQueueSize > this.capacityPerHour) {
            this.currentQueueSize = this.capacityPerHour;
        }
    }

    public int getCurrentQueueSize() {
        return currentQueueSize;
    }

    // Business rule: currentQueueSize cannot exceed capacityPerHour.
    public void setCurrentQueueSize(int currentQueueSize) {
        if (currentQueueSize < 0) {
            throw new IllegalArgumentException("Current queue size cannot be negative.");
        }
        if (currentQueueSize > capacityPerHour) {
            throw new IllegalArgumentException("Current queue size cannot exceed capacityPerHour.");
        }
        this.currentQueueSize = currentQueueSize;
    }

    public boolean isAtCapacity() {
        return currentQueueSize >= capacityPerHour;
    }

    public void acceptOrder(Order order) {
        Objects.requireNonNull(order, "Order must not be null.");
        if (isAtCapacity()) {
            throw new IllegalStateException("Restaurant is at full capacity and cannot accept more orders.");
        }
        setCurrentQueueSize(this.currentQueueSize + 1);
    }
}
