package bg.autoservice.model;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
public class ReportedIssue {

    @Id
    @GeneratedValue
    private UUID uuid;

    @ManyToOne
    private final ServiceOrder serviceOrder;

    private List<String> description = new ArrayList<>();


    public ReportedIssue(){
        this.serviceOrder = new ServiceOrder();
    }
    public ReportedIssue(ServiceOrder serviceOrder) {
        this.serviceOrder = serviceOrder;
    }

    public UUID getUuid() {
        return uuid;
    }

    public ServiceOrder getServiceOrder() {
        return serviceOrder;
    }

    public List<String> getDescription() {
        return description;
    }


    public void addDescriptionNote(String descriptionNote){
        description.add(descriptionNote);
    }
}
