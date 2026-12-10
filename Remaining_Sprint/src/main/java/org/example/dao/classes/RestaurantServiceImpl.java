package org.example.dao.classes;

import org.example.dao.interfaces.RestaurantService;
import org.example.entity.Restaurant;
import org.example.util.DBConnectionUtil;

import java.sql.*;
import java.util.*;

public class RestaurantServiceImpl implements RestaurantService {

    @Override
    public Restaurant getRestaurantById(int restaurantId) {
        Restaurant restaurant = null;

        try (Connection con = DBConnectionUtil.getConnection()) {
            String sql = "select * from restaurant where restaurantId = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, restaurantId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                restaurant = new Restaurant(rs.getInt("restaurantId"), rs.getString("name"), rs.getString("cuisine"), rs.getString("city"), rs.getInt("capacityPerHour"));
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return restaurant;
    }

    @Override
    public List<Restaurant> getAllRestaurants() {
        List<Restaurant> list = new ArrayList<>();

        try (Connection con = DBConnectionUtil.getConnection()) {
            String sql = "select * from restaurant";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Restaurant restaurant = new Restaurant(rs.getInt("restaurantId"), rs.getString("name"), rs.getString("cuisine"), rs.getString("city"), rs.getInt("capacityPerHour"));

                list.add(restaurant);
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return list;
    }

    @Override
    public String addRestaurant(Restaurant restaurantData) {
        int val = 0;

        try (Connection con = DBConnectionUtil.getConnection()) {
            String sql = "insert into restaurant(name, cuisine, city, capacityPerHour) values (?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, restaurantData.getName());
            ps.setString(2, restaurantData.getCuisine());
            ps.setString(3, restaurantData.getCity());
            ps.setInt(4, restaurantData.getCapacityPerHour());

            val = ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return val == 1 ? "Restaurant Added Successfully" : "Restaurant Not Added";
    }
    @Override
    public Restaurant updateRestaurant(Restaurant restaurantData) {

        try (Connection con = DBConnectionUtil.getConnection()) {

            String sql = "update restaurant set name = ?, cuisine = ?, city = ?, capacityPerHour = ? where restaurantId = ?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, restaurantData.getName());
            ps.setString(2, restaurantData.getCuisine());
            ps.setString(3, restaurantData.getCity());
            ps.setInt(4, restaurantData.getCapacityPerHour());
            ps.setInt(5, restaurantData.getRestaurantId());

            int val = ps.executeUpdate();

            if (val == 1) {
                return restaurantData;
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return null;
    }

    @Override
    public String deleteRestaurant(int restaurantId) {
        int val = 0;

        try (Connection con = DBConnectionUtil.getConnection()) {
            String sql = "delete from restaurant where restaurantId = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, restaurantId);

            val = ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return val == 1 ? "Restaurant Deleted Successfully" : "Restaurant Not Found";
    }
}
