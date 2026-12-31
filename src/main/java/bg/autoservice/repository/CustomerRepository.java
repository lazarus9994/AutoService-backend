package bg.autoservice.repository;

import bg.autoservice.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, UUID> {

    Optional<Customer> findByFullName(String customerFullName);

    List<Customer> findByFullNameContainingIgnoreCase(String search);
}
