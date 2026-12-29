package bg.autoservice.controller;

import bg.autoservice.dto.DtoToServiceWork;
import bg.autoservice.dto.ServiceWorkToDto;
import bg.autoservice.service.ServiceWorkService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class ServiceWorkController {

    private final ServiceWorkService serviceWorkService;

    public ServiceWorkController(ServiceWorkService serviceWorkService) {
        this.serviceWorkService = serviceWorkService;
    }

    @GetMapping("/api/serviceWork/{orderId}")
    public ResponseEntity<List<ServiceWorkToDto>> getAll(@PathVariable String orderId){
        return ResponseEntity.ok(serviceWorkService.getAll(orderId));
    }

    @PostMapping("/api/serviceWork/{orderId}")
    public ResponseEntity<Void> addServiceWork(@PathVariable String orderId, @Valid @RequestBody DtoToServiceWork dtoToServiceWork){
        serviceWorkService.addServiceWork(orderId, dtoToServiceWork);

        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @DeleteMapping("/api/serviceWork/{orderId}/{workId}")
    public ResponseEntity<Void> deleteServiceWork(@PathVariable String orderId, @PathVariable String workId){
        serviceWorkService.deleteServiceWork(orderId, workId);

        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
