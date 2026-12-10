
package org.example.operations;

import org.example.dao.classes.RestaurantServiceImpl;
import org.example.entity.Restaurant;

import java.util.List;
import java.util.Scanner;

public class RestaurantOperation {

    private static RestaurantServiceImpl service = new RestaurantServiceImpl();

    public static void performOperation(Scanner sc) {
        boolean flag = true;

        while (flag) {
            System.out.println("---- Restaurant Operation ----");
            System.out.println("1. Display Restaurant By Id");
            System.out.println("2. Display All Restaurants");
            System.out.println("3. Add New Restaurant");
            System.out.println("4. Update Restaurant");
            System.out.println("5. Delete Restaurant");
            System.out.println("6. Exit from the operation");
            System.out.println("Enter the Choice : ");

            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1 -> {
                    System.out.println("Enter Restaurant Id to fetch : ");
                    int restaurantId = Integer.parseInt(sc.nextLine());

                    Restaurant restaurant = service.getRestaurantById(restaurantId);

                    if (restaurant == null) {
                        System.out.println("No Restaurant Available");
                    } else {
                        System.out.println(stringFormat(restaurant));
                    }
                }
                case 2 -> {
                    System.out.println("All Restaurant Records");
                    List<Restaurant> restaurantsList = service.getAllRestaurants();

                    if (restaurantsList.isEmpty()) {
                        System.out.println("No Restaurants Available");
                    } else {
                        for (Restaurant restaurant : restaurantsList) {
                            System.out.println(stringFormat(restaurant));
                        }
                    }
                }
                case 3 -> {
                    System.out.println("Enter Restaurant Name : ");
                    String name = sc.nextLine();

                    System.out.println("Enter Cuisine : ");
                    String cuisine = sc.nextLine();

                    System.out.println("Enter City : ");
                    String city = sc.nextLine();

                    System.out.println("Enter Capacity Per Hour : ");
                    int capacityPerHour = Integer.parseInt(sc.nextLine());

                    Restaurant restaurant = new Restaurant(name, cuisine, city, capacityPerHour);

                    System.out.println(service.addRestaurant(restaurant));
                }
                case 4 -> {
                    System.out.println("Enter Restaurant ID : ");
                    int restaurantId = Integer.parseInt(sc.nextLine());

                    System.out.println("Enter Restaurant Name : ");
                    String name = sc.nextLine();

                    System.out.println("Enter Cuisine : ");
                    String cuisine = sc.nextLine();

                    System.out.println("Enter City : ");
                    String city = sc.nextLine();

                    System.out.println("Enter Capacity Per Hour : ");
                    int capacityPerHour = Integer.parseInt(sc.nextLine());

                    Restaurant updateRestaurant = new Restaurant(restaurantId, name, cuisine, city, capacityPerHour);

                    Restaurant updated = service.updateRestaurant(updateRestaurant);

                    if (updated != null) {
                        System.out.println("Restaurant Updated Successfully");
                    } else {
                        System.out.println("Restaurant Not Updated");
                    }
                }
                case 5 -> {
                    System.out.println("Enter Restaurant Id to Delete : ");
                    int deleteById = Integer.parseInt(sc.nextLine());

                    System.out.println(service.deleteRestaurant(deleteById));
                }
                case 6 -> {
                    System.out.println("Exit from the Restaurant Operation");
                    flag = false;
                }
                default -> {
                    System.out.println("Invalid Choice");
                    flag = false;
                }
            }
        }
    }

    public static String stringFormat(Restaurant restaurant) {
        return String.format(
                "RestaurantId : %d | Name : %s | Cuisine : %s | City : %s | CapacityPerHour : %d", restaurant.getRestaurantId(),
                restaurant.getName(),
                restaurant.getCuisine(),
                restaurant.getCity(),
                restaurant.getCapacityPerHour()
        );
    }
}
