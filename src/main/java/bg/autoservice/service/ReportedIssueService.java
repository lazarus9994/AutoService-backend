package bg.autoservice.service;

import bg.autoservice.repository.ReportedIssueRepository;
import org.springframework.stereotype.Service;

@Service
public class ReportedIssueService {

    private final ReportedIssueRepository reportedIssueRepository;

    public ReportedIssueService(ReportedIssueRepository reportedIssueRepository) {
        this.reportedIssueRepository = reportedIssueRepository;
    }
}
