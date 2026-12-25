package bg.autoservice.controller;

import bg.autoservice.dto.DtoToVehicle;
import bg.autoservice.dto.VehicleToDto;
import bg.autoservice.service.VehicleService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@Controller
public class VehicleController {

    private final VehicleService vehicleService;

    public VehicleController(VehicleService vehicleService) {
        this.vehicleService = vehicleService;
    }

    @GetMapping("/api/vehicles")
    public ResponseEntity<List<VehicleToDto>> getAllVehicles(){
        return ResponseEntity.ok(vehicleService.getAllVehicles());
    }

    @GetMapping("/api/vehicles/{vin}")
    public ResponseEntity<VehicleToDto> getVehicleByVin(@PathVariable String vin){
        return ResponseEntity.ok(vehicleService.getVehicleByVin(vin));
    }

    //TODO return appropriate codes depending on success or failure of adding new vehicle
    @PostMapping("/api/vehicles/addVehicle")
    public ResponseEntity<Void> addVehicle(@RequestBody @Valid DtoToVehicle dtoToVehicle){
        vehicleService.addVehicle(dtoToVehicle);
        return ResponseEntity.noContent().build();
    }

}
