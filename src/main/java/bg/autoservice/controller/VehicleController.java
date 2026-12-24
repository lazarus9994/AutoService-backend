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

@Controller
public class VehicleController {

    private final VehicleService vehicleService;

    public VehicleController(VehicleService vehicleService) {
        this.vehicleService = vehicleService;
    }


    @GetMapping("/api/vehicle/{vin}")
    public ResponseEntity<VehicleToDto> getVehicleByVin(@PathVariable String vin){
        return ResponseEntity.ok(vehicleService.getVehicleByVin(vin));
    }

    @PostMapping("/api/vehicle/addVehicle")
    public ResponseEntity<Void> addVehicle(@RequestBody @Valid DtoToVehicle dtoToVehicle){
        vehicleService.addVehicle(dtoToVehicle);
    }

}
