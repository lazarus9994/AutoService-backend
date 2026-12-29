package bg.autoservice.controller;

import bg.autoservice.dto.DtoToUsedMaterials;
import bg.autoservice.dto.UsedMaterialsToDto;
import bg.autoservice.service.UsedMaterialsService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class UsedMaterialsController {

    private final UsedMaterialsService usedMaterialsService;

    public UsedMaterialsController(UsedMaterialsService usedMaterialsService) {
        this.usedMaterialsService = usedMaterialsService;
    }

    @GetMapping("api/usedMaterials/{orderId}")
    public ResponseEntity<List<UsedMaterialsToDto>> getAllMaterials(@PathVariable String orderId){
        return ResponseEntity.ok(usedMaterialsService.getAll(orderId));
    }

    @PostMapping("/api/usedMaterials/{orderId}")
    public ResponseEntity<Void> addMaterials(@PathVariable String orderId, @Valid @RequestBody DtoToUsedMaterials dtoToUsedMaterials){
        usedMaterialsService.addMaterials(orderId, dtoToUsedMaterials);

        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @DeleteMapping("/api/usedMaterials/{orderId}/{materialId}")
    public ResponseEntity<Void> removeMaterials(@PathVariable String orderId, @PathVariable String materialId){
        usedMaterialsService.removeMaterials(orderId, materialId);

        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
