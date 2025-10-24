package tn.pi.service;

import tn.pi.entities.Customer;

import java.util.List;

public interface CustomerService {
    Customer getCustomerById(Long customerId);
    List<Customer> getAllCustomers();
    Customer createCustomer(Customer customer);
    void updateCustomer(Customer customer);
    void deleteCustomer(Long customerId);


}
