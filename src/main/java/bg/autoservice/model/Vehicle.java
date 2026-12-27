package bg.autoservice.model;


import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
public class Vehicle {

    @Id
    @GeneratedValue
    private UUID uuid;

    @ManyToOne()
    private final Customer customer;

    private final String registrationNumber;

    private final String vin;

    private final String make;

    private final String model;

    private final LocalDateTime manufactureYear;

    @OneToMany(mappedBy = "vehicle")
    private final List<ServiceOrder> serviceOrderList;

    protected Vehicle(){
        this.customer = new Customer();
        this.registrationNumber = "Default";
        this.vin = "Default";
        this.make = "Default";
        this.model = "Default";
        this.manufactureYear = LocalDateTime.now();
        this.serviceOrderList = new ArrayList<>();
    }

    public Vehicle(Customer customer, String registrationNumber, String vin, String make, String model, LocalDateTime manufactureYear) {
        this.customer = customer;
        this.registrationNumber = registrationNumber;
        this.vin = vin;
        this.make = make;
        this.model = model;
        this.manufactureYear = manufactureYear;
        this.serviceOrderList = new ArrayList<>();
    }

    public UUID getUuid() {
        return uuid;
    }

    public Customer getCustomer() {
        return customer;
    }

    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public String getVin() {
        return vin;
    }

    public String getMake() {
        return make;
    }

    public String getModel() {
        return model;
    }

    public LocalDateTime getManufactureYear() {
        return manufactureYear;
    }

    public List<ServiceOrder> getServiceOrderList() {
        return serviceOrderList;
    }
}
