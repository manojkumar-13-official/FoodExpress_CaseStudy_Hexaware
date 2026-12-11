
package org.example.operations;

import org.example.dao.classes.ReportGenerator;
import org.example.entity.Order;
import org.example.entity.OrderItem;
import org.example.entity.Rider;

import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class ReportGeneratorOperation {

    public static void performOperation(Scanner sc, List<Order> orders, List<OrderItem> items, List<Rider> riders) {

        boolean flag = true;

        while (flag) {

            System.out.println("\n---- Report Generator Operation ----");
            System.out.println("1. Get Top Selling Items");
            System.out.println("2. Get Busiest Restaurants");
            System.out.println("3. Get Average Delivery Time By Restaurant");
            System.out.println("4. Get Idle Riders");
            System.out.println("5. Get Revenue By Restaurant");
            System.out.println("6. Get Frequent Customers");
            System.out.println("7. Exit from the operation");

            System.out.println("Enter the Choice : ");
            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1 -> {
                    System.out.println("Enter Number of Top Selling Items : ");
                    int topN = Integer.parseInt(sc.nextLine());

                    List<Map.Entry<Integer, Integer>> result =
                            ReportGenerator.getTopSellingItems(items, topN);

                    if (result.isEmpty()) {
                        System.out.println("No Selling Items Available");
                    } else {
                        System.out.println("Top Selling Items");

                        for (Map.Entry<Integer, Integer> entry : result) {
                            System.out.println("ItemId : " + entry.getKey() + " | Quantity Sold : " + entry.getValue());
                        }
                    }
                }

                case 2 -> {
                    System.out.println("Enter Number of Top Restaurants : ");
                    int topN = Integer.parseInt(sc.nextLine());

                    List<Map.Entry<Integer, Long>> result =
                            ReportGenerator.getBusiestRestaurants(orders, topN);

                    if (result.isEmpty()) {
                        System.out.println("No Restaurant Records Available");
                    } else {
                        System.out.println("Busiest Restaurants");

                        for (Map.Entry<Integer, Long> entry : result) {
                            System.out.println(
                                    "RestaurantId : " + entry.getKey()
                                            + " | Total Orders : " + entry.getValue()
                            );
                        }
                    }
                }

                case 3 -> {
                    Map<Integer, Double> result =
                            ReportGenerator.getAverageDeliveryTimeByRestaurant(orders);

                    if (result.isEmpty()) {
                        System.out.println("No Delivery Records Available");
                    } else {
                        System.out.println("Average Delivery Time By Restaurant");

                        for (Map.Entry<Integer, Double> entry : result.entrySet()) {
                            System.out.println(
                                    "RestaurantId : " + entry.getKey()
                                            + " | Average Delivery Time : "
                                            + String.format("%.2f minutes", entry.getValue())
                            );
                        }
                    }
                }

                case 4 -> {
                    List<Rider> result =
                            ReportGenerator.getIdleRiders(riders);

                    if (result.isEmpty()) {
                        System.out.println("No Idle Riders Available");
                    } else {
                        System.out.println("Idle Riders");

                        for (Rider rider : result) {
                            System.out.println(
                                    "RiderId : " + rider.getRiderId()
                                            + " | FirstName : " + rider.getFirstName()
                                            + " | LastName : " + rider.getLastName()
                                            + " | VehicleType : " + rider.getVehicleType()
                                            + " | Status : " + rider.getStatus()
                            );
                        }
                    }
                }

                case 5 -> {
                    Map<Integer, Double> result =
                            ReportGenerator.getRevenueByRestaurant(orders);

                    if (result.isEmpty()) {
                        System.out.println("No Revenue Records Available");
                    } else {
                        System.out.println("Revenue By Restaurant");

                        for (Map.Entry<Integer, Double> entry : result.entrySet()) {
                            System.out.println(
                                    "RestaurantId : " + entry.getKey()
                                            + " | Total Revenue : "
                                            + String.format("%.2f", entry.getValue())
                            );
                        }
                    }
                }

                case 6 -> {
                    System.out.println("Enter Minimum Number of Orders : ");
                    int minOrders = Integer.parseInt(sc.nextLine());

                    Map<Integer, Long> result =
                            ReportGenerator.getFrequentCustomers(orders, minOrders);

                    if (result.isEmpty()) {
                        System.out.println("No Frequent Customers Available");
                    } else {
                        System.out.println("Frequent Customers");

                        for (Map.Entry<Integer, Long> entry : result.entrySet()) {
                            System.out.println(
                                    "CustomerId : " + entry.getKey()
                                            + " | Total Orders : " + entry.getValue()
                            );
                        }
                    }
                }

                case 7 -> {
                    System.out.println("Exit from the Report Generator Operation");
                    flag = false;
                }

                default -> {
                    System.out.println("Invalid Choice");
                }
            }
        }
    }
}
