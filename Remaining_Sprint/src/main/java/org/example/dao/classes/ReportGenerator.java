package org.example.dao.classes;

import org.example.entity.Order;
import org.example.entity.OrderItem;
import org.example.entity.OrderStatus;
import org.example.entity.Rider;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.*;

public class ReportGenerator {

    // Configure the idle threshold here.
    private static final long IDLE_THRESHOLD_MINUTES = 30;

    // 1. Get Top Selling Items
    public static List<Map.Entry<Integer, Integer>> getTopSellingItems(
            List<OrderItem> items, int topN) {

        Map<Integer, Integer> itemSales = new HashMap<>();

        List<Map.Entry<Integer, Integer>> result = new ArrayList<>();

        if (items == null || items.isEmpty() || topN <= 0) {
            return result;
        }

        for (OrderItem item : items) {
            if (item != null) {
                int itemId = item.getItemId();
                int quantity = item.getQuantity();

                itemSales.put(
                        itemId,
                        itemSales.getOrDefault(itemId, 0) + quantity
                );
            }
        }

        result.addAll(itemSales.entrySet());

        result.sort((a, b) ->
                Integer.compare(b.getValue(), a.getValue()));

        if (result.size() > topN) {
            return new ArrayList<>(result.subList(0, topN));
        }

        return result;
    }

    // 2. Get Busiest Restaurants
    public static List<Map.Entry<Integer, Long>> getBusiestRestaurants(
            List<Order> orders, int topN) {

        Map<Integer, Long> restaurantOrders = new HashMap<>();

        List<Map.Entry<Integer, Long>> result = new ArrayList<>();

        if (orders == null || orders.isEmpty() || topN <= 0) {
            return result;
        }

        for (Order order : orders) {
            if (order != null) {
                int restaurantId = order.getRestaurantId();

                restaurantOrders.put(
                        restaurantId,
                        restaurantOrders.getOrDefault(restaurantId, 0L) + 1
                );
            }
        }

        result.addAll(restaurantOrders.entrySet());

        result.sort((a, b) ->
                Long.compare(b.getValue(), a.getValue()));

        if (result.size() > topN) {
            return new ArrayList<>(result.subList(0, topN));
        }

        return result;
    }

    // 3. Get Average Delivery Time By Restaurant
    public static Map<Integer, Double> getAverageDeliveryTimeByRestaurant(
            List<Order> orders) {

        Map<Integer, Long> totalMinutes = new HashMap<>();
        Map<Integer, Integer> deliveryCounts = new HashMap<>();

        Map<Integer, Double> result = new LinkedHashMap<>();

        if (orders == null || orders.isEmpty()) {
            return result;
        }

        for (Order order : orders) {
            if (order != null
                    && order.getStatus() == OrderStatus.DELIVERED
                    && order.getOrderDate() != null
                    && order.getDeliveredAt() != null) {

                long minutes = Duration.between(
                        order.getOrderDate(),
                        order.getDeliveredAt()
                ).toMinutes();

                if (minutes >= 0) {
                    int restaurantId = order.getRestaurantId();

                    totalMinutes.put(
                            restaurantId,
                            totalMinutes.getOrDefault(restaurantId, 0L) + minutes
                    );

                    deliveryCounts.put(
                            restaurantId,
                            deliveryCounts.getOrDefault(restaurantId, 0) + 1
                    );
                }
            }
        }

        for (Integer restaurantId : totalMinutes.keySet()) {
            double average = (double) totalMinutes.get(restaurantId)
                    / deliveryCounts.get(restaurantId);

            result.put(restaurantId, average);
        }

        return result;
    }

    // 4. Get Idle Riders
    public static List<Rider> getIdleRiders(List<Rider> riders) {

        List<Rider> idleRiders = new ArrayList<>();

        if (riders == null || riders.isEmpty()) {
            return idleRiders;
        }

        LocalDateTime currentTime = LocalDateTime.now();

        for (Rider rider : riders) {
            if (rider != null
                    && "AVAILABLE".equalsIgnoreCase(rider.getStatus())
                    && rider.getAvailableSince() != null) {

                long idleMinutes = Duration.between(
                        rider.getAvailableSince(),
                        currentTime
                ).toMinutes();

                if (idleMinutes > IDLE_THRESHOLD_MINUTES) {
                    idleRiders.add(rider);
                }
            }
        }

        return idleRiders;
    }

    // 5. Get Revenue By Restaurant
    public static Map<Integer, Double> getRevenueByRestaurant(List<Order> orders) {

        Map<Integer, Double> revenue = new HashMap<>();
        Map<Integer, Double> result = new LinkedHashMap<>();

        if (orders == null || orders.isEmpty()) {
            return result;
        }

        for (Order order : orders) {
            if (order != null) {
                int restaurantId = order.getRestaurantId();

                revenue.put(restaurantId, revenue.getOrDefault(restaurantId, 0.0) + order.getTotalAmount());
            }
        }

        List<Map.Entry<Integer, Double>> entries = new ArrayList<>(revenue.entrySet());

        entries.sort((a, b) -> Double.compare(b.getValue(), a.getValue()));

        for (Map.Entry<Integer, Double> entry : entries) {
            result.put(entry.getKey(), entry.getValue());
        }

        return result;
    }

    // 6. Get Frequent Customers
    public static Map<Integer, Long> getFrequentCustomers(List<Order> orders, int minOrders) {

        Map<Integer, Long> customerOrders = new HashMap<>();
        Map<Integer, Long> result = new LinkedHashMap<>();

        if (orders == null || orders.isEmpty() || minOrders < 0) {
            return result;
        }

        for (Order order : orders) {
            if (order != null) {
                int customerId = order.getCustomerId();

                customerOrders.put(customerId, customerOrders.getOrDefault(customerId, 0L) + 1);
            }
        }

        List<Map.Entry<Integer, Long>> entries = new ArrayList<>(customerOrders.entrySet());

        entries.sort((a, b) -> Long.compare(b.getValue(), a.getValue()));

        for (Map.Entry<Integer, Long> entry : entries) {
            if (entry.getValue() > minOrders) {
                result.put(entry.getKey(), entry.getValue());
            }
        }

        return result;
    }
}
