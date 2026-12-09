package org.example.dao;

import org.example.entity.Customer;

import java.util.List;

public interface CustomerService {
    Customer getCustomerById(int customerId);
    List<Customer> getAllCustomers();
    String addCustomer(Customer newCustomer);
    Customer updateCustomer(Customer updateCustomer);
    String deleteCustomer(int customerId);
}
