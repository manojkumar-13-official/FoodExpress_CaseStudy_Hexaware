package org.example.dao;

import org.example.entity.Customer;
import org.example.util.DBConnectionUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CustomerServiceImpl implements CustomerService{
    @Override
    public Customer getCustomerById(int customerId) {
        Customer customer = null;
        try(Connection con = DBConnectionUtil.getConnection()){
            String sql = "select * from customer where customerId = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1,customerId);
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                customer = new Customer(rs.getInt("customerId"),rs.getString("firstname"),rs.getString("lastname"),rs.getString("phone"),rs.getString("address"));
            }

        }catch(SQLException e){
            System.out.println(e.getMessage());
        }
        return customer;
    }

    @Override
    public List<Customer> getAllCustomers() {
        List<Customer> customers = new ArrayList<>();
        try(Connection con = DBConnectionUtil.getConnection()){
            String sql = "select * from customer";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                Customer customer = new Customer(rs.getInt("customerId"),rs.getString("firstname"),rs.getString("lastname"),rs.getString("phone"),rs.getString("address"));
                customers.add(customer);
            }

        }catch(SQLException e){
            System.out.println(e.getMessage());
        }
        return customers;
    }

    @Override
    public String addCustomer(Customer newCustomer) {
        return "";
    }

    @Override
    public Customer updateCustomer(Customer updateCustomer) {
        return null;
    }

    @Override
    public String deleteCustomer(int customerId) {
        return "";
    }
}
