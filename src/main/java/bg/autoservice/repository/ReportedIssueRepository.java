package bg.autoservice.repository;

import bg.autoservice.model.ReportedIssue;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ReportedIssueRepository extends JpaRepository<ReportedIssue, UUID> {
}
