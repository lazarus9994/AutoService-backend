package bg.autoservice.model;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

import java.math.BigDecimal;
import java.util.UUID;

@Entity
public class ServiceWork {
    @Id
    @GeneratedValue
    private UUID uuid;

    @ManyToOne
    private final ServiceOrder serviceOrder;

    private final String description;

    private final BigDecimal price;

    protected ServiceWork(){
        this.serviceOrder = new ServiceOrder();
        this.description = "Default";
        this.price = BigDecimal.ZERO;
    }
    public ServiceWork(ServiceOrder serviceOrder, String description, BigDecimal price) {
        this.serviceOrder = serviceOrder;
        this.description = description;
        this.price = price;
    }

    public String getDescription() {
        return description;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public UUID getUuid() {
        return uuid;
    }

    public void setUuid(UUID uuid) {
        this.uuid = uuid;
    }
}
