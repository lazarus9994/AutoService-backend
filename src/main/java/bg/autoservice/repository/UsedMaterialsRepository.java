package bg.autoservice.repository;

import bg.autoservice.model.ServiceWork;
import bg.autoservice.model.UsedMaterials;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface UsedMaterialsRepository extends JpaRepository<UsedMaterials, UUID> {

    List<UsedMaterials> findAllByServiceOrder_Uuid(UUID uuid);

    Optional<UsedMaterials> findByUuidAndServiceOrder_Uuid(UUID materialId, UUID orderId);


}
