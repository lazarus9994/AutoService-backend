package bg.autoservice.repository;

import bg.autoservice.model.ServiceOrder;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ServiceOrderRepository extends JpaRepository<ServiceOrder, UUID> {

    Optional<List<ServiceOrder>> findAllByVehicle_Vin(String vin);
}
