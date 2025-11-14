package com.example.service;

import java.util.List;

import com.example.dao.CustomerDAO;
import com.example.model.Customer;

public class CustomerService {
    private CustomerDAO dao = new CustomerDAO();

    public void addCustomer(Customer customer) {
        dao.save(customer);
    }

    public List<Customer> getCustomers() {
        return dao.getAll();
    }
}
