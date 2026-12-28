package bg.autoservice.model;


import bg.autoservice.enums.ConditionNoteStage;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
public class ConditionNote {

    @Id
    @GeneratedValue
    private UUID uuid;

    @ManyToOne
    private final ServiceOrder serviceOrder;

    private ConditionNoteStage conditionNoteStage;

    @ElementCollection
    private final List<String> description = new ArrayList<>();

    public ConditionNote(){
        this.serviceOrder = new ServiceOrder();
    }

    public ConditionNote(ServiceOrder serviceOrder, ConditionNoteStage conditionNoteStage) {
        this.serviceOrder = serviceOrder;
        this.conditionNoteStage = conditionNoteStage;
    }

    public UUID getUuid() {
        return uuid;
    }

    public ServiceOrder getServiceOrder() {
        return serviceOrder;
    }

    public ConditionNoteStage getConditionNoteStage() {
        return conditionNoteStage;
    }

    public List<String> getDescription() {
        return description;
    }

    public void addDescriptionNote(String descriptionNote){
        description.add(descriptionNote);
    }
}
