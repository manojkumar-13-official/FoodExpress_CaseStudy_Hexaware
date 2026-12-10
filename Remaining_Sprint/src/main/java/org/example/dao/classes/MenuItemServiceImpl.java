
package org.example.dao.classes;

import org.example.dao.interfaces.MenuItemService;
import org.example.entity.MenuItem;
import org.example.util.DBConnectionUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MenuItemServiceImpl implements MenuItemService {

    @Override
    public MenuItem getMenuItemById(int itemId) {
        MenuItem item = null;

        try (Connection con = DBConnectionUtil.getConnection()) {

            String sql = "select * from menuitem where itemId = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, itemId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                item = new MenuItem(rs.getInt("itemId"), rs.getInt("restaurantId"), rs.getString("itemName"), rs.getDouble("price"));
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return item;
    }

    @Override
    public List<MenuItem> getAllMenuItems() {
        List<MenuItem> menuItems = new ArrayList<>();

        try (Connection con = DBConnectionUtil.getConnection()) {

            String sql = "select * from menuitem";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                MenuItem item = new MenuItem(
                        rs.getInt("itemId"),
                        rs.getInt("restaurantId"),
                        rs.getString("itemName"),
                        rs.getDouble("price")
                );

                menuItems.add(item);
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return menuItems;
    }

    @Override
    public String addMenuItem(MenuItem menuItemData) {
        int val = 0;

        try (Connection con = DBConnectionUtil.getConnection()) {

            String sql = "insert into menuitem(restaurantId, itemName, price) values (?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, menuItemData.getRestaurantId());
            ps.setString(2, menuItemData.getItemName());
            ps.setDouble(3, menuItemData.getPrice());

            val = ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return val == 1 ? "Menu Item Added Successfully" : "Menu Item Not Added";
    }

    @Override
    public MenuItem updateMenuItem(MenuItem menuItemData) {

        try (Connection con = DBConnectionUtil.getConnection()) {

            String sql = "update menuitem set restaurantId = ?, itemName = ?, price = ? where itemId = ?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, menuItemData.getRestaurantId());
            ps.setString(2, menuItemData.getItemName());
            ps.setDouble(3, menuItemData.getPrice());
            ps.setInt(4, menuItemData.getItemId());

            int val = ps.executeUpdate();

            if (val == 1) {
                return menuItemData;
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return null;
    }

    @Override
    public String deleteMenuItem(int itemId) {
        int val = 0;

        try (Connection con = DBConnectionUtil.getConnection()) {

            String sql = "delete from menuitem where itemId = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, itemId);

            val = ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return val == 1 ? "Menu Item Deleted Successfully" : "Menu Item Not Found";
    }
}
