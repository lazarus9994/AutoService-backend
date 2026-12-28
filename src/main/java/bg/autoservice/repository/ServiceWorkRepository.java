package bg.autoservice.repository;

import bg.autoservice.model.ServiceWork;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface ServiceWorkRepository extends JpaRepository<ServiceWork, UUID> {
}
