package bg.autoservice.service;

import bg.autoservice.dto.DtoToReportedIssue;
import bg.autoservice.enums.OrderStatus;
import bg.autoservice.exception.OrderClosedException;
import bg.autoservice.exception.OrderNotFoundException;
import bg.autoservice.mapper.ReportedIssueMapper;
import bg.autoservice.model.ReportedIssue;
import bg.autoservice.model.ServiceOrder;
import bg.autoservice.repository.ReportedIssueRepository;
import bg.autoservice.repository.ServiceOrderRepository;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class ReportedIssueService {

    private final ReportedIssueRepository reportedIssueRepository;
    private final ServiceOrderRepository serviceOrderRepository;
    private final ReportedIssueMapper reportedIssueMapper;

    public ReportedIssueService(ReportedIssueRepository reportedIssueRepository, ServiceOrderRepository serviceOrderRepository, ReportedIssueMapper reportedIssueMapper) {
        this.reportedIssueRepository = reportedIssueRepository;
        this.serviceOrderRepository = serviceOrderRepository;
        this.reportedIssueMapper = reportedIssueMapper;
    }

    @Transactional
    public void addReportedIssue(String orderId, @Valid DtoToReportedIssue dtoToReportedIssue) {
        ServiceOrder serviceOrder = serviceOrderRepository.findById(UUID.fromString(orderId)).orElseThrow(() -> new OrderNotFoundException(orderId));

        if (serviceOrder.getOrderStatus() == OrderStatus.CLOSED){
            throw new OrderClosedException();
        }

        ReportedIssue reportedIssue = new ReportedIssue(serviceOrder);
        reportedIssue.addDescriptionNote(dtoToReportedIssue.description());
        serviceOrder.addReportedIssue(reportedIssue);
        reportedIssueRepository.save(reportedIssue);

    }
}
