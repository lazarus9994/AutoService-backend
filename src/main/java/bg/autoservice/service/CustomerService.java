package bg.autoservice.service;


import bg.autoservice.dto.CustomerDto;
import bg.autoservice.model.Customer;
import bg.autoservice.repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
public class CustomerService {

    private final CustomerRepository customerRepository;


    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }


    public Customer findById(UUID uuid){
        Optional<Customer> customerOptional = customerRepository.findById(uuid);

        //TODO If customer is not present propagate exception to frontend
        return customerOptional.orElse(null);
    }

    public void addCustomer(CustomerDto customerDto){
        Customer customer = new Customer(
                customerDto.fullName(),
                customerDto.phone(),
                customerDto.email()
        );

        customerRepository.save(customer);
    }
}
