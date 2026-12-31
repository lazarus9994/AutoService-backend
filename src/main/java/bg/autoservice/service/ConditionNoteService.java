package bg.autoservice.service;


import bg.autoservice.dto.DtoToConditionNote;
import bg.autoservice.enums.ConditionNoteStage;
import bg.autoservice.enums.OrderStatus;
import bg.autoservice.exception.OrderClosedException;
import bg.autoservice.exception.OrderNotFoundException;
import bg.autoservice.model.ConditionNote;
import bg.autoservice.model.ServiceOrder;
import bg.autoservice.repository.ConditionNoteRepository;
import bg.autoservice.repository.ServiceOrderRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class ConditionNoteService {

    private final ConditionNoteRepository conditionNoteRepository;
    private final ServiceOrderRepository serviceOrderRepository;

    public ConditionNoteService(ConditionNoteRepository conditionNoteRepository, ServiceOrderRepository serviceOrderRepository) {
        this.conditionNoteRepository = conditionNoteRepository;
        this.serviceOrderRepository = serviceOrderRepository;
    }

    @Transactional
    public void addConditionNote(String orderId, DtoToConditionNote dtoToConditionNote) {
        ServiceOrder serviceOrder = serviceOrderRepository.findById(UUID.fromString(orderId)).orElseThrow(() -> new OrderNotFoundException(orderId));

        if (serviceOrder.getOrderStatus() == OrderStatus.CLOSED){
            throw new OrderClosedException();
        }
        ConditionNote conditionNote = new ConditionNote(serviceOrder, ConditionNoteStage.AT_REPAIR);

        for (String description : dtoToConditionNote.description()){
            conditionNote.addDescriptionNote(description);
        }
        conditionNoteRepository.save(conditionNote);
    }
}
