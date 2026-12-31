package bg.autoservice.repository;

import bg.autoservice.model.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface VehicleRepository extends JpaRepository<Vehicle, UUID> {

    Optional<Vehicle> findVehicleByVin(String vin);

    List<Vehicle> findByVinContainingIgnoreCaseOrRegistrationNumberContainingIgnoreCaseOrCustomer_FullNameContainingIgnoreCase(
            String vin, String registrationNumber, String fullName
    );
}
