package bg.autoservice.repository;

import bg.autoservice.model.ServiceWork;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface ServiceWorkRepository extends JpaRepository<ServiceWork, UUID> {

    List<ServiceWork> findAllByServiceOrder_Uuid(UUID uuid);

    Optional<ServiceWork> findByUuidAndServiceOrder_Uuid(UUID workId, UUID orderId);

}
