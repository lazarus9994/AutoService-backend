package bg.autoservice.controller;


import bg.autoservice.dto.CustomerToDto;
import bg.autoservice.dto.DtoToCustomer;
import bg.autoservice.service.CustomerService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
@EnableWebSecurity
public class CustomerController {

    private final CustomerService customerService;


    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @GetMapping("api/customers")
    public ResponseEntity<List<CustomerToDto>> getAllCustomers(){
        return ResponseEntity.ok(customerService.getAllCustomers());
    }

    @GetMapping("api/customers/{fullName}")
    public List<CustomerToDto> getCustomersByName(@RequestParam String fullName){
        return customerService.findByFullName(fullName);
    }

    @PostMapping("/api/addCustomer")
    public ResponseEntity<Void> addCustomer(@RequestBody @Valid DtoToCustomer dtoToCustomer){
        customerService.addCustomer(dtoToCustomer);
        return ResponseEntity.noContent().build();
    }
}
