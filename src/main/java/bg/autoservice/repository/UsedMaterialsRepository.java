package bg.autoservice.repository;

import bg.autoservice.model.UsedMaterials;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface UsedMaterialsRepository extends JpaRepository<UsedMaterials, UUID> {
}
