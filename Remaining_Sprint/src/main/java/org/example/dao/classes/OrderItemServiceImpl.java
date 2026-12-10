package org.example.dao.classes;

import org.example.dao.interfaces.OrderItemService;
import org.example.entity.OrderItem;
import org.example.util.DBConnectionUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class OrderItemServiceImpl implements OrderItemService {

    @Override
    public OrderItem getOrderItemById(int orderItemId) {
        OrderItem orderItem = null;

        try (Connection con = DBConnectionUtil.getConnection()) {

            String sql = "SELECT * FROM orderitem WHERE orderItemId = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, orderItemId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                orderItem = new OrderItem(
                        rs.getInt("orderItemId"),
                        rs.getInt("orderId"),
                        rs.getInt("itemId"),
                        rs.getInt("quantity")
                );
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return orderItem;
    }

    @Override
    public List<OrderItem> getAllOrderItems() {
        List<OrderItem> orderItems = new ArrayList<>();

        try (Connection con = DBConnectionUtil.getConnection()) {

            String sql = "SELECT * FROM orderitem";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                OrderItem orderItem = new OrderItem(rs.getInt("orderItemId"), rs.getInt("orderId"), rs.getInt("itemId"), rs.getInt("quantity")
                );

                orderItems.add(orderItem);
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return orderItems;
    }

    @Override
    public String addOrderItem(OrderItem orderItemData) {
        int val = 0;

        try (Connection con = DBConnectionUtil.getConnection()) {

            String sql = "INSERT INTO orderitem(orderId, itemId, quantity) VALUES (?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, orderItemData.getOrderId());
            ps.setInt(2, orderItemData.getItemId());
            ps.setInt(3, orderItemData.getQuantity());

            val = ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return val == 1 ? "Order Item Added Successfully" : "Order Item Not Added";
    }

    @Override
    public OrderItem updateOrderItem(OrderItem orderItemData) {

        try (Connection con = DBConnectionUtil.getConnection()) {

            String sql = "UPDATE orderitem SET orderId = ?, itemId = ?, quantity = ? WHERE orderItemId = ?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, orderItemData.getOrderId());
            ps.setInt(2, orderItemData.getItemId());
            ps.setInt(3, orderItemData.getQuantity());
            ps.setInt(4, orderItemData.getOrderItemId());

            int val = ps.executeUpdate();

            if (val == 1) {
                return orderItemData;
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return null;
    }

    @Override
    public String deleteOrderItem(int orderItemId) {
        int val = 0;

        try (Connection con = DBConnectionUtil.getConnection()) {

            String sql = "DELETE FROM orderitem WHERE orderItemId = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, orderItemId);

            val = ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return val == 1 ? "Order Item Deleted Successfully" : "Order Item Not Found";
    }
}
