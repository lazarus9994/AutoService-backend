package bg.autoservice.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

import java.math.BigDecimal;
import java.util.UUID;

@Entity
public class UsedMaterials {
    @Id
    @GeneratedValue
    private UUID uuid;

    @ManyToOne
    private final ServiceOrder serviceOrder;

    private final String description;

    private final BigDecimal price;

    private final BigDecimal quantity;

    protected UsedMaterials(){
        this.serviceOrder = new ServiceOrder();
        this.description = "Default";
        this.price = BigDecimal.ZERO;
        this.quantity = BigDecimal.ZERO;
    }
    public UsedMaterials(ServiceOrder serviceOrder, String description, BigDecimal price, BigDecimal quantity) {
        this.serviceOrder = serviceOrder;
        this.description = description;
        this.price = price;
        this.quantity = quantity;
    }

    public String getDescription() {
        return description;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public BigDecimal getQuantity() {
        return quantity;
    }

    public BigDecimal calculateTotal(){
        return this.quantity.multiply(this.price);
    }

    public UUID getUuid() {
        return uuid;
    }

    public void setUuid(UUID uuid) {
        this.uuid = uuid;
    }
}
