package bg.autoservice.repository;

import bg.autoservice.model.ConditionNote;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ConditionNoteRepository extends JpaRepository<ConditionNote, UUID> {
}
