
package org.example.operations;

import org.example.dao.classes.OrderServiceImpl;
import org.example.entity.Order;
import org.example.entity.OrderStatus;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Scanner;

public class OrderOperation {

    private static OrderServiceImpl service = new OrderServiceImpl();

    public static void performOperation(Scanner sc) {
        boolean flag = true;

        while (flag) {
            System.out.println("---- Order Operation ----");
            System.out.println("1. Display Order By Id");
            System.out.println("2. Display All Orders");
            System.out.println("3. Add New Order");
            System.out.println("4. Update Order");
            System.out.println("5. Delete Order");
            System.out.println("6. Exit from the operation");
            System.out.println("Enter the Choice : ");

            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1 -> {
                    System.out.println("Enter Order Id to fetch : ");
                    int orderId = Integer.parseInt(sc.nextLine());

                    Order order = service.getOrderById(orderId);

                    if (order == null) {
                        System.out.println("No Order Available");
                    } else {
                        System.out.println(stringFormat(order));
                    }
                }
                case 2 -> {
                    System.out.println("All Order Records");
                    List<Order> ordersList = service.getAllOrders();

                    if (ordersList.isEmpty()) {
                        System.out.println("No Orders Available");
                    } else {
                        for (Order order : ordersList) {
                            System.out.println(stringFormat(order));
                        }
                    }
                }
                case 3 -> {
                    System.out.println("Enter Customer Id : ");
                    int customerId = Integer.parseInt(sc.nextLine());

                    System.out.println("Enter Restaurant Id : ");
                    int restaurantId = Integer.parseInt(sc.nextLine());

                    System.out.println("Enter Rider Id : ");
                    int riderId = Integer.parseInt(sc.nextLine());

                    System.out.println("Enter Order Date (yyyy-MM-ddTHH:mm:ss) : ");
                    LocalDateTime orderDate = LocalDateTime.parse(sc.nextLine());

                    System.out.println("Enter Order Status : ");
                    OrderStatus status = OrderStatus.valueOf(sc.nextLine().toUpperCase());

                    System.out.println("Enter Total Amount : ");
                    double totalAmount = Double.parseDouble(sc.nextLine());

                    Order order = new Order(customerId, restaurantId, riderId, orderDate, status, totalAmount);

                    System.out.println(service.addOrder(order));
                }
                case 4 -> {
                    System.out.println("Enter Order ID : ");
                    int orderId = Integer.parseInt(sc.nextLine());

                    System.out.println("Enter Customer Id : ");
                    int customerId = Integer.parseInt(sc.nextLine());

                    System.out.println("Enter Restaurant Id : ");
                    int restaurantId = Integer.parseInt(sc.nextLine());

                    System.out.println("Enter Rider Id : ");
                    int riderId = Integer.parseInt(sc.nextLine());

                    System.out.println("Enter Order Date (yyyy-MM-ddTHH:mm:ss) : ");
                    LocalDateTime orderDate = LocalDateTime.parse(sc.nextLine());

                    System.out.println("Enter Order Status : ");
                    OrderStatus status = OrderStatus.valueOf(sc.nextLine().toUpperCase());

                    System.out.println("Enter Total Amount : ");
                    double totalAmount = Double.parseDouble(sc.nextLine());

                    Order updateOrder = new Order(orderId, customerId, restaurantId, riderId, orderDate, status, totalAmount);

                    Order updated = service.updateOrder(updateOrder);

                    if (updated != null) {
                        System.out.println("Order Updated Successfully");
                    } else {
                        System.out.println("Order Not Updated");
                    }
                }
                case 5 -> {
                    System.out.println("Enter Order Id to Delete : ");
                    int deleteById = Integer.parseInt(sc.nextLine());

                    System.out.println(service.deleteOrder(deleteById));
                }
                case 6 -> {
                    System.out.println("Exit from the Order Operation");
                    flag = false;
                }
                default -> {
                    System.out.println("Invalid Choice");
                    flag = false;
                }
            }
        }
    }

    public static String stringFormat(Order order) {
        return String.format(
                "OrderId : %d | CustomerId : %d | RestaurantId : %d | RiderId : %d | OrderDate : %s | Status : %s | TotalAmount : %.2f",
                order.getOrderId(),
                order.getCustomerId(),
                order.getRestaurantId(),
                order.getRiderId(),
                order.getOrderDate(),
                order.getStatus(),
                order.getTotalAmount()
        );
    }
}
