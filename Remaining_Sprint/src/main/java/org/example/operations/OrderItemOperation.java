
package org.example.operations;

import org.example.dao.classes.OrderItemServiceImpl;
import org.example.entity.OrderItem;

import java.util.List;
import java.util.Scanner;

public class OrderItemOperation {

    private static OrderItemServiceImpl service = new OrderItemServiceImpl();

    public static void performOperation(Scanner sc) {
        boolean flag = true;

        while (flag) {
            System.out.println("---- Order Item Operation ----");
            System.out.println("1. Display Order Item By Id");
            System.out.println("2. Display All Order Items");
            System.out.println("3. Add New Order Item");
            System.out.println("4. Update Order Item");
            System.out.println("5. Delete Order Item");
            System.out.println("6. Exit from the operation");
            System.out.println("Enter the Choice : ");

            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1 -> {
                    System.out.println("Enter Order Item Id to fetch : ");
                    int orderItemId = Integer.parseInt(sc.nextLine());

                    OrderItem orderItem = service.getOrderItemById(orderItemId);

                    if (orderItem == null) {
                        System.out.println("No Order Item Available");
                    } else {
                        System.out.println(stringFormat(orderItem));
                    }
                }
                case 2 -> {
                    System.out.println("All Order Item Records");
                    List<OrderItem> orderItemsList = service.getAllOrderItems();

                    if (orderItemsList.isEmpty()) {
                        System.out.println("No Order Items Available");
                    } else {
                        for (OrderItem orderItem : orderItemsList) {
                            System.out.println(stringFormat(orderItem));
                        }
                    }
                }
                case 3 -> {
                    System.out.println("Enter Order Id : ");
                    int orderId = Integer.parseInt(sc.nextLine());

                    System.out.println("Enter Item Id : ");
                    int itemId = Integer.parseInt(sc.nextLine());

                    System.out.println("Enter Quantity : ");
                    int quantity = Integer.parseInt(sc.nextLine());

                    OrderItem orderItem = new OrderItem(orderId, itemId, quantity);

                    System.out.println(service.addOrderItem(orderItem));
                }
                case 4 -> {
                    System.out.println("Enter Order Item ID : ");
                    int orderItemId = Integer.parseInt(sc.nextLine());

                    System.out.println("Enter Order Id : ");
                    int orderId = Integer.parseInt(sc.nextLine());

                    System.out.println("Enter Item Id : ");
                    int itemId = Integer.parseInt(sc.nextLine());

                    System.out.println("Enter Quantity : ");
                    int quantity = Integer.parseInt(sc.nextLine());

                    OrderItem updateOrderItem = new OrderItem(orderItemId, orderId, itemId, quantity);

                    OrderItem updated = service.updateOrderItem(updateOrderItem);

                    if (updated != null) {
                        System.out.println("Order Item Updated Successfully");
                    } else {
                        System.out.println("Order Item Not Updated");
                    }
                }
                case 5 -> {
                    System.out.println("Enter Order Item Id to Delete : ");
                    int deleteById = Integer.parseInt(sc.nextLine());

                    System.out.println(service.deleteOrderItem(deleteById));
                }
                case 6 -> {
                    System.out.println("Exit from the Order Item Operation");
                    flag = false;
                }
                default -> {
                    System.out.println("Invalid Choice");
                    flag = false;
                }
            }
        }
    }

    public static String stringFormat(OrderItem orderItem) {
        return String.format(
                "OrderItemId : %d | OrderId : %d | ItemId : %d | Quantity : %d",
                orderItem.getOrderItemId(),
                orderItem.getOrderId(),
                orderItem.getItemId(),
                orderItem.getQuantity()
        );
    }
}
