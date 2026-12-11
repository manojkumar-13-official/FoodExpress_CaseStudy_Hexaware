package org.example.main;

import org.example.dao.classes.OrderItemServiceImpl;
import org.example.dao.classes.OrderServiceImpl;
import org.example.dao.classes.RiderServiceImpl;
import org.example.entity.Order;
import org.example.entity.OrderItem;
import org.example.entity.Rider;
import org.example.operations.*;
import org.example.util.DBConnectionUtil;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class FoodExpressMain {
    static Connection con = null;
    static Scanner sc = new Scanner(System.in);
    static void main() {
        OrderServiceImpl orderService = new OrderServiceImpl();
        OrderItemServiceImpl orderItemService = new OrderItemServiceImpl();
        RiderServiceImpl riderService = new RiderServiceImpl();

        List<Order> ordersList = orderService.getAllOrders();

        List<OrderItem> orderItemsList = orderItemService.getAllOrderItems();

        List<Rider> ridersList = riderService.getAllRiders();

        try{
            con = DBConnectionUtil.getConnection();

            if(con!=null){
                System.out.println("Connection Established..");
            }

            boolean flag = true;
            while(flag){
                System.out.println("---- Food Express Application ----");
                System.out.println("1. Customer Operations");
                System.out.println("2. Restaurant Operations");
                System.out.println("3. MenuItem Operations");
                System.out.println("4. Rider Operations");
                System.out.println("5. Order Operations");
                System.out.println("6. OrderItem Operations");
                System.out.println("7. Domain Operations");
                System.out.println("8. Reports Operations");
                System.out.println("9. Concurrency Operations");
                System.out.println("10. Customer Operations");
                System.out.println();
                System.out.println("Enter the Option : ");
                int option = Integer.parseInt(sc.nextLine());
                switch(option){
                    case 1 ->{
                        CustomerOperation.performOperation(sc);
                    }
                    case 2->{
                        RestaurantOperation.performOperation(sc);
                    }
                    case 3->{
                        MenuItemOperation.performOperation(sc);
                    }
                    case 4->{
                        RiderOperation.performOperation(sc);
                    }
                    case 5 ->{
                        OrderOperation.performOperation(sc);
                    }
                    case 8 ->{
                        ReportGeneratorOperation.performOperation(sc,ordersList,orderItemsList,ridersList);
                    }
                    case 6->{
                        OrderItemOperation.performOperation(sc);
                    }
                    case 10 ->{
                        System.out.println("Exit from th operations");
                        flag = false;
                    }
                    default->{
                        System.out.println("Invalid Option");
                        flag = false;
                    }
                }
            }
        }catch(SQLException e){
            System.out.println(e.getMessage());
        }
    }
}
