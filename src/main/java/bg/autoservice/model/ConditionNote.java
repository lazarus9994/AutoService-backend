package bg.autoservice.model;


import bg.autoservice.enums.ConditionNoteStage;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

import java.security.Provider;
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

    private List<String> description;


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
