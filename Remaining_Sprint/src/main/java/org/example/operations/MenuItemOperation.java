
package org.example.operations;

import org.example.dao.classes.MenuItemServiceImpl;
import org.example.entity.MenuItem;

import java.util.List;
import java.util.Scanner;

public class MenuItemOperation {

    private static MenuItemServiceImpl service = new MenuItemServiceImpl();

    public static void performOperation(Scanner sc) {
        boolean flag = true;

        while (flag) {
            System.out.println("---- Menu Item Operation ----");
            System.out.println("1. Display Menu Item By Id");
            System.out.println("2. Display All Menu Items");
            System.out.println("3. Add New Menu Item");
            System.out.println("4. Update Menu Item");
            System.out.println("5. Delete Menu Item");
            System.out.println("6. Exit from the operation");
            System.out.println("Enter the Choice : ");

            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1 -> {
                    System.out.println("Enter Item Id to fetch : ");
                    int itemId = Integer.parseInt(sc.nextLine());

                    MenuItem menuItem = service.getMenuItemById(itemId);

                    if (menuItem == null) {
                        System.out.println("No Menu Item Available");
                    } else {
                        System.out.println(stringFormat(menuItem));
                    }
                }
                case 2 -> {
                    System.out.println("All Menu Item Records");
                    List<MenuItem> menuItemsList = service.getAllMenuItems();

                    if (menuItemsList.isEmpty()) {
                        System.out.println("No Menu Items Available");
                    } else {
                        for (MenuItem menuItem : menuItemsList) {
                            System.out.println(stringFormat(menuItem));
                        }
                    }
                }
                case 3 -> {
                    System.out.println("Enter Restaurant Id : ");
                    int restaurantId = Integer.parseInt(sc.nextLine());

                    System.out.println("Enter Item Name : ");
                    String itemName = sc.nextLine();

                    System.out.println("Enter Price : ");
                    double price = Double.parseDouble(sc.nextLine());

                    MenuItem menuItem = new MenuItem(restaurantId, itemName, price);

                    System.out.println(service.addMenuItem(menuItem));
                }
                case 4 -> {
                    System.out.println("Enter Item ID : ");
                    int itemId = Integer.parseInt(sc.nextLine());

                    System.out.println("Enter Restaurant Id : ");
                    int restaurantId = Integer.parseInt(sc.nextLine());

                    System.out.println("Enter Item Name : ");
                    String itemName = sc.nextLine();

                    System.out.println("Enter Price : ");
                    double price = Double.parseDouble(sc.nextLine());

                    MenuItem updateMenuItem =
                            new MenuItem(itemId, restaurantId, itemName, price);

                    MenuItem updated = service.updateMenuItem(updateMenuItem);

                    if (updated != null) {
                        System.out.println("Menu Item Updated Successfully");
                    } else {
                        System.out.println("Menu Item Not Updated");
                    }
                }
                case 5 -> {
                    System.out.println("Enter Item Id to Delete : ");
                    int deleteById = Integer.parseInt(sc.nextLine());

                    System.out.println(service.deleteMenuItem(deleteById));
                }
                case 6 -> {
                    System.out.println("Exit from the Menu Item Operation");
                    flag = false;
                }
                default -> {
                    System.out.println("Invalid Choice");
                    flag = false;
                }
            }
        }
    }

    public static String stringFormat(MenuItem menuItem) {
        return String.format(
                "ItemId : %d | RestaurantId : %d | ItemName : %s | Price : %.2f",
                menuItem.getItemId(),
                menuItem.getRestaurantId(),
                menuItem.getItemName(),
                menuItem.getPrice()
        );
    }
}
