package tn.pi;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import tn.pi.entities.Customer;
import tn.pi.reposotories.CustomerRepo;

@SpringBootApplication

public class MsCustomerServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(MsCustomerServiceApplication.class, args);
        System.out.println("ms customer service application started successfully");
    }
    @Bean
    //create initial data
    public CommandLineRunner commandLineRunner(CustomerRepo customerRepo) {
        return args -> {
            //1
            Customer customer1 = Customer.builder().name("ali").email("ali@gmail.com").mobileNumber("49848").build();
            customerRepo.save(customer1);

            //2
            Customer customer2 = new Customer();
            customer2.setName("ala");
            customer2.setEmail("ala@gmail.com");
            customer2.setMobileNumber("4888448");
            customerRepo.save(customer2);

            //3
            Customer customer3 = new Customer(null, "salah","salah@gmail.com","1522515");
            customerRepo.save(customer3);
        };

    }

}
