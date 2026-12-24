package bg.autoservice.service;


import bg.autoservice.dto.CustomerToDto;
import bg.autoservice.dto.DtoToCustomer;
import bg.autoservice.mapper.CustomerMapper;
import bg.autoservice.model.Customer;
import bg.autoservice.repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class CustomerService {

    private final CustomerRepository customerRepository;
    private final CustomerMapper customerMapper;


    public CustomerService(CustomerRepository customerRepository, CustomerMapper customerMapper) {
        this.customerRepository = customerRepository;
        this.customerMapper = customerMapper;
    }


    public Customer findById(UUID uuid){
        Optional<Customer> customerOptional = customerRepository.findById(uuid);

        //TODO If customer is not present propagate exception to frontend
        return customerOptional.orElse(null);
    }

    public void addCustomer(DtoToCustomer dtoToCustomer){
        Customer customer = new Customer(
                dtoToCustomer.fullName(),
                dtoToCustomer.phone(),
                dtoToCustomer.email()
        );

        customerRepository.save(customer);

        System.out.println("Customer added!");
    }

    public List<CustomerToDto> getAllCustomers() {
        return customerRepository.findAll().stream().map(customerMapper::toDto).toList();
    }

    public List<CustomerToDto> findByFullName(String fullName) {
        List<Customer> customerList = customerRepository.findByFullName(fullName).isEmpty() ? List.of() : customerRepository.findByFullName(fullName).stream().map(customer -> customer.get()).toList();
        return customerList.isEmpty() ? List.of() : customerList.stream().map(customerMapper::toDto).toList();
    }
}
