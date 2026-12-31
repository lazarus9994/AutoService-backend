package bg.autoservice.controller;


import bg.autoservice.dto.CustomerToDto;
import bg.autoservice.dto.DtoToCustomer;
import bg.autoservice.service.CustomerService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@EnableWebSecurity
public class CustomerController {

    private final CustomerService customerService;


    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @GetMapping("api/customers")
    public ResponseEntity<List<CustomerToDto>> getAllCustomers(@RequestParam(name = "search", required = false) String search){
        return ResponseEntity.ok(customerService.getAllCustomers(search));
    }

    @GetMapping("api/customers/{fullName}")
    public ResponseEntity<CustomerToDto> getCustomersByName(@PathVariable String fullName){
        return ResponseEntity.ofNullable(customerService.findByFullName(fullName));
    }

    @PostMapping("/api/addCustomer")
    public ResponseEntity<Void> addCustomer(@RequestBody @Valid DtoToCustomer dtoToCustomer){
        customerService.addCustomer(dtoToCustomer);
        return ResponseEntity.noContent().build();
    }
}
