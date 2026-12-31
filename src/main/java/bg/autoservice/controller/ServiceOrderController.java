package bg.autoservice.controller;


import bg.autoservice.dto.CompleteOrderRequest;
import bg.autoservice.dto.DtoToServiceOrder;
import bg.autoservice.dto.ServiceOrderDetailsDto;
import bg.autoservice.dto.ServiceOrderToDto;
import bg.autoservice.service.ServiceOrderService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@Controller
public class ServiceOrderController {

    private final ServiceOrderService serviceOrderService;

    public ServiceOrderController(ServiceOrderService serviceOrderService) {
        this.serviceOrderService = serviceOrderService;
    }

    @GetMapping("api/serviceOrder/{vin}/orders")
    public ResponseEntity<List<ServiceOrderToDto>> getOrdersByVin(@PathVariable String vin){
        return ResponseEntity.ok(serviceOrderService.getOrdersByVin(vin));
    }

    @GetMapping("/api/serviceOrder/{uuid}")
    public ResponseEntity<ServiceOrderDetailsDto> getOrderById(@PathVariable String uuid){
        return ResponseEntity.ok(serviceOrderService.getOrderById(uuid));
    }

    @GetMapping("/api/serviceOrders")
    public ResponseEntity<List<ServiceOrderToDto>> getAllServiceOrders(){
        return ResponseEntity.ok(serviceOrderService.getAllServiceOrders());
    }

    @PostMapping("api/serviceOrder/addOrder")
    public ResponseEntity<Void> addOrder(@Valid @RequestBody DtoToServiceOrder dtoToServiceOrder){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String currentPrincipalName = authentication.getName();

        serviceOrderService.addOrder(dtoToServiceOrder, currentPrincipalName);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/api/serviceOrder/{uuid}/complete")
    public ResponseEntity<Void> completeOrder(@PathVariable("uuid") String orderId, @Valid @RequestBody CompleteOrderRequest request){
        serviceOrderService.completeOrder(orderId, request);

        return ResponseEntity.status(HttpStatus.CREATED).build();
    }
}
