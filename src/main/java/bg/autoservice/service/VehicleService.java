package bg.autoservice.service;

import bg.autoservice.dto.DtoToVehicle;
import bg.autoservice.dto.VehicleToDto;
import bg.autoservice.exception.CustomerNotFoundException;
import bg.autoservice.exception.VehicleAlreadyExistsException;
import bg.autoservice.exception.VehicleNotFoundException;
import bg.autoservice.mapper.VehicleMapper;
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
    private final VehicleMapper vehicleMapper;

    public VehicleService(CustomerRepository customerRepository, VehicleRepository vehicleRepository, VehicleMapper vehicleMapper) {
        this.customerRepository = customerRepository;
        this.vehicleRepository = vehicleRepository;
        this.vehicleMapper = vehicleMapper;
    }

    @Transactional
    public void addVehicle(DtoToVehicle dtoToVehicle){

        Optional<Customer> customerOptional = customerRepository.findByFullName(dtoToVehicle.customerFullName());

//        if (customersOptional.size() > 1){
//            //TODO If there is more than one customer with the name provided propagate exception
//        }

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
            }else throw new VehicleAlreadyExistsException(dtoToVehicle.vin());
        }else throw new CustomerNotFoundException(dtoToVehicle.customerFullName());


    }

    public VehicleToDto getVehicleByVin(String vin) {
        Optional<Vehicle> vehicle = vehicleRepository.findVehicleByVin(vin);
        if (vehicle.isPresent()){
            return vehicleMapper.toDto(vehicle.get());
        }else throw new VehicleNotFoundException(vin);
    }

    public List<VehicleToDto> getAllVehicles() {
        return vehicleRepository.findAll().stream().map(vehicleMapper::toDto).toList();
    }

    public List<VehicleToDto> getAllVehicles(String search){
        if (search == null || search.isBlank()) {
            return getAllVehicles();
        }

        String query = search.strip();
        return vehicleRepository
                .findByVinContainingIgnoreCaseOrRegistrationNumberContainingIgnoreCaseOrCustomer_FullNameContainingIgnoreCase(query, query, query)
                .stream().map(vehicleMapper::toDto)
                .toList();
    }
}
