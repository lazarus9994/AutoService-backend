package bg.autoservice.service;

import bg.autoservice.dto.DtoToVehicle;
import bg.autoservice.dto.VehicleToDto;
import bg.autoservice.model.Customer;
import bg.autoservice.model.Vehicle;
import bg.autoservice.repository.CustomerRepository;
import bg.autoservice.repository.VehicleRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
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
    public void addVehicle(DtoToVehicle dtoToVehicle){

        List<Optional<Customer>> customersOptional = customerRepository.findByFullName(dtoToVehicle.customerFullName());

        if (customersOptional.size() > 1){
            //TODO If there is more than one customer with the name provided propagate exception
        }

        Optional<Customer> customerOptional = customerRepository.findByFullName(dtoToVehicle.customerFullName()).stream().findFirst().get();

        if (customerOptional.isPresent()){
            if (vehicleRepository.findVehicleByVin(dtoToVehicle.vin()).isEmpty()){
                Vehicle vehicle = new Vehicle(
                        customerOptional.get(),
                        dtoToVehicle.registrationNumber(),
                        dtoToVehicle.vin(),
                        dtoToVehicle.make(),
                        dtoToVehicle.model(),
                        dtoToVehicle.manufactureYear()
                );

                vehicleRepository.save(vehicle);
                customerOptional.get().addVehicle(vehicle);
                customerRepository.save(customerOptional.get());
            }
            //TODO If vehicle vin already exist propagate exception to frontend
        }

        //TODO If customer does not exist propagate exception to frontend

    }

    public VehicleToDto getVehicleByVin(String vin) {
        Optional<Vehicle> vehicle = vehicleRepository.findVehicleByVin(vin);
        if (vehicle.isPresent()){
            return new VehicleToDto(vehicle.get().getCustomer().getFullName(), vehicle.get().getRegistrationNumber(), vehicle.get().getVin(), vehicle.get().getMake(), vehicle.get().getModel(), vehicle.get().getManufactureYear());
        }

        //TODO if vehicle is not present propagate exception to frontend
        return null;
    }
}
