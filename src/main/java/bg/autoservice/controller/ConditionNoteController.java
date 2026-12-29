package bg.autoservice.controller;

import bg.autoservice.dto.DtoToConditionNote;
import bg.autoservice.service.ConditionNoteService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

@Controller
public class ConditionNoteController {

    private final ConditionNoteService conditionNoteService;


    public ConditionNoteController(ConditionNoteService conditionNoteService) {
        this.conditionNoteService = conditionNoteService;
    }


    @PostMapping("/api/conditionNote/{orderId}")
    public ResponseEntity<Void> addConditionNote(@PathVariable String orderId, @Valid @RequestBody DtoToConditionNote dtoToConditionNote){
        conditionNoteService.addConditionNote(orderId, dtoToConditionNote);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }
}
