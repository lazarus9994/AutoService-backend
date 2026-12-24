package bg.autoservice.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.hibernate.annotations.Fetch;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
public class Customer {

    @Id
    @GeneratedValue
    private UUID uuid;

    @NotNull
    @NotBlank
    private final String fullName;

    //TODO Create custom annotation
    @NotBlank
    private final String phone;


    @Email
    private final String email;

    @OneToMany(fetch = FetchType.EAGER)
    private final List<Vehicle> vehicleList;


    protected Customer(){
        this.fullName = "Default";
        this.phone = "Default";
        this.email = "Default";
        this.vehicleList = new ArrayList<>();
    }

    public Customer(String fullName, String phone, String email) {
        this.fullName = fullName;
        this.phone = phone;
        this.email = email;
        this.vehicleList = new ArrayList<>();
    }

    public UUID getUuid() {
        return uuid;
    }

    public String getFullName() {
        return fullName;
    }

    public String getPhone() {
        return phone;
    }

    public String getEmail() {
        return email;
    }

    public List<Vehicle> getVehicleList() {
        return vehicleList;
    }

    public void addVehicle(Vehicle vehicle){
        vehicleList.add(vehicle);
    }
}
