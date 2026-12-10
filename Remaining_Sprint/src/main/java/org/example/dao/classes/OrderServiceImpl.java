package org.example.dao.classes;

import org.example.dao.interfaces.OrderService;
import org.example.entity.Order;
import org.example.entity.OrderStatus;
import org.example.util.DBConnectionUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class OrderServiceImpl implements OrderService {

    @Override
    public Order getOrderById(int orderId) {
        Order order = null;

        try (Connection con = DBConnectionUtil.getConnection()) {

            String sql = "select * from orders where orderId = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, orderId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                order = new Order(
                        rs.getInt("orderId"),
                        rs.getInt("customerId"),
                        rs.getInt("restaurantId"),
                        rs.getInt("riderId"),
                        rs.getTimestamp("orderDate").toLocalDateTime(),
                        OrderStatus.valueOf(rs.getString("status")),
                        rs.getDouble("totalAmount")
                );
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return order;
    }

    @Override
    public List<Order> getAllOrders() {
        List<Order> orders = new ArrayList<>();

        try (Connection con = DBConnectionUtil.getConnection()) {

            String sql = "select * from orders";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Order order = new Order(
                        rs.getInt("orderId"),
                        rs.getInt("customerId"),
                        rs.getInt("restaurantId"),
                        rs.getInt("riderId"),
                        rs.getTimestamp("orderDate").toLocalDateTime(),
                        OrderStatus.valueOf(rs.getString("status")),
                        rs.getDouble("totalAmount")
                );

                orders.add(order);
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return orders;
    }

    @Override
    public String addOrder(Order orderData) {
        int val = 0;

        try (Connection con = DBConnectionUtil.getConnection()) {

            String sql = "insert into orders(customerId, restaurantId, riderId, orderDate, status, totalAmount) values (?, ?, ?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, orderData.getCustomerId());
            ps.setInt(2, orderData.getRestaurantId());
            ps.setInt(3, orderData.getRiderId());
            ps.setTimestamp(4, Timestamp.valueOf(orderData.getOrderDate()));
            ps.setString(5, orderData.getStatus().name());
            ps.setDouble(6, orderData.getTotalAmount());

            val = ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return val == 1 ? "Order Added Successfully" : "Order Not Added";
    }

    @Override
    public Order updateOrder(Order orderData) {

        try (Connection con = DBConnectionUtil.getConnection()) {

            String sql = "update orders set customerId = ?, restaurantId = ?, riderId = ?, orderDate = ?, status = ?, totalAmount = ? where orderId = ?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, orderData.getCustomerId());
            ps.setInt(2, orderData.getRestaurantId());
            ps.setInt(3, orderData.getRiderId());
            ps.setTimestamp(4, Timestamp.valueOf(orderData.getOrderDate()));
            ps.setString(5, orderData.getStatus().toString());
            ps.setDouble(6, orderData.getTotalAmount());
            ps.setInt(7, orderData.getOrderId());

            int val = ps.executeUpdate();

            if (val == 1) {
                return orderData;
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return null;
    }

    @Override
    public String deleteOrder(int orderId) {
        int val = 0;

        try (Connection con = DBConnectionUtil.getConnection()) {

            String sql = "delete from orders where orderId = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, orderId);

            val = ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return val == 1 ? "Order Deleted Successfully" : "Order Not Found";
    }
}
