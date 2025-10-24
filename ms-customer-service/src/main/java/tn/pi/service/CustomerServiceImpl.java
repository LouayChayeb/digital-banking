package tn.pi.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.pi.entities.Customer;
import tn.pi.exeptions.CustomerNotfoundException;
import tn.pi.exeptions.PhoneAlreadyExistsException;
import tn.pi.reposotories.CustomerRepo;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {
    private final CustomerRepo customerRepo;

    @Override
    public Customer getCustomerById(Long customerId) {
        Optional<Customer> OptionalCustomer = customerRepo.findById(customerId);
        if (OptionalCustomer.isEmpty()) {
            throw new CustomerNotfoundException("Customer not found");
        }
        return OptionalCustomer.get();
    }

    @Override
    public List<Customer> getAllCustomers() {

        List<Customer> customerList = customerRepo.findAll();
        if (customerList.isEmpty()) {
            throw new CustomerNotfoundException("No Customer found");
        }
        return customerList;
    }


    @Override
    public Customer createCustomer(Customer customer) {
        List<Customer> customerList = customerRepo.findAll();
        if (customerRepo.findByMobileNumber(customer.getMobileNumber()).isPresent()) {
            throw new PhoneAlreadyExistsException(
                    "Customer with phone number already exists."
            );
        }

        // Save if not found
        return customerRepo.save(customer);
    }

    @Override
    public void updateCustomer(Customer customer) {

    }

    @Override
    public void deleteCustomer(Long customerId) {

    }
}
