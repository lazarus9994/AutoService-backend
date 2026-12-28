package bg.autoservice.controller;

import bg.autoservice.dto.DtoToReportedIssue;
import bg.autoservice.service.ReportedIssueService;
import jakarta.validation.Valid;
import org.springframework.http.HttpCookie;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@Controller
public class ReportedIssueController {

    private final ReportedIssueService reportedIssueService;

    public ReportedIssueController(ReportedIssueService reportedIssueService) {
        this.reportedIssueService = reportedIssueService;
    }

    @PostMapping("/api/reportedIssue/{orderId}")
    public ResponseEntity<Void> addReportedIssue(@PathVariable String orderId, @Valid @RequestBody DtoToReportedIssue dtoToReportedIssue){
        reportedIssueService.addReportedIssue(orderId, dtoToReportedIssue);

        return ResponseEntity.status(HttpStatus.CREATED).build();
    }
}
