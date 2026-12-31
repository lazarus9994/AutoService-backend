package bg.autoservice.service;


import bg.autoservice.dto.CustomerToDto;
import bg.autoservice.dto.DtoToCustomer;
import bg.autoservice.exception.CustomerNotFoundException;
import bg.autoservice.mapper.CustomerMapper;
import bg.autoservice.model.Customer;
import bg.autoservice.repository.CustomerRepository;
import org.springframework.transaction.annotation.Transactional;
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

        if (customerOptional.isPresent()){
            return customerOptional.get();
        }else throw new CustomerNotFoundException(uuid);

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

    public List<CustomerToDto> getAllCustomers(String search) {
        if (search == null || search.isBlank()) {
            return getAllCustomers();
        }

        String query = search.strip();
        return customerRepository.findByFullNameContainingIgnoreCase(query).stream().map(customerMapper::toDto).toList();
    }

    @Transactional(readOnly = true)
    public CustomerToDto findByFullName(String fullName) {

        Optional<Customer> customerOptional = customerRepository.findByFullName(fullName);

        if (customerOptional.isPresent()){
            return customerMapper.toDto(customerOptional.get());
        }else throw new CustomerNotFoundException(fullName);
    }
}
