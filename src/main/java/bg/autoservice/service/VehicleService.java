package bg.autoservice.service;

import bg.autoservice.dto.VehicleDto;
import bg.autoservice.model.Customer;
import bg.autoservice.model.Vehicle;
import bg.autoservice.repository.CustomerRepository;
import bg.autoservice.repository.VehicleRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.beans.Transient;
import java.util.Optional;

@Service
public class VehicleService {

    private final CustomerRepository customerRepository;
    private final VehicleRepository vehicleRepository;

    public VehicleService(CustomerRepository customerRepository, VehicleRepository vehicleRepository) {
        this.customerRepository = customerRepository;
        this.vehicleRepository = vehicleRepository;
    }

    @Transactional
    public void addVehicle(VehicleDto vehicleDto){

        Optional<Customer> customerOptional = customerRepository.findByFullName(vehicleDto.customerFullName());

        if (customerOptional.isPresent()){
            if (vehicleRepository.findVehicleByVin(vehicleDto.vin()).isEmpty()){
                Vehicle vehicle = new Vehicle(
                        customerOptional.get(),
                        vehicleDto.registrationNumber(),
                        vehicleDto.vin(),
                        vehicleDto.make(),
                        vehicleDto.model(),
                        vehicleDto.manufactureYear()
                );

                vehicleRepository.save(vehicle);
                customerOptional.get().addVehicle(vehicle);
                customerRepository.save(customerOptional.get());
            }
            //TODO If vehicle vin already exist propagate exception to frontend
        }

        //TODO If customer does not exist propagate exception to frontend

    }
}
