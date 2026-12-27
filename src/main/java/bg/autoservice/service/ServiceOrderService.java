package bg.autoservice.service;


import bg.autoservice.dto.DtoToServiceOrder;
import bg.autoservice.dto.ServiceOrderToDto;
import bg.autoservice.enums.ConditionNoteStage;
import bg.autoservice.mapper.ServiceOrderMapper;
import bg.autoservice.model.ConditionNote;
import bg.autoservice.model.ReportedIssue;
import bg.autoservice.model.ServiceOrder;
import bg.autoservice.model.Vehicle;
import bg.autoservice.repository.ServiceOrderRepository;
import bg.autoservice.repository.VehicleRepository;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ServiceOrderService {

    private final ServiceOrderRepository serviceOrderRepository;
    private final ServiceOrderMapper serviceOrderMapper;


    public ServiceOrderService(ServiceOrderRepository serviceOrderRepository, ServiceOrderMapper serviceOrderMapper){
        this.serviceOrderRepository = serviceOrderRepository;
        this.serviceOrderMapper = serviceOrderMapper;
    }


    public List<ServiceOrderToDto> getAllServiceOrders() {
        return serviceOrderRepository.findAll().stream().map(serviceOrderMapper::toDto).toList();
    }

    public List<ServiceOrderToDto> getOrdersByVin(String vin) {
        return serviceOrderRepository.findAllByVehicle_Vin(vin).get().stream().map(serviceOrderMapper::toDto).toList();
    }

    @Transactional
    public void addOrder(@Valid DtoToServiceOrder dtoToServiceOrder, String currentPrincipalName) {
        ServiceOrder serviceOrder = new ServiceOrder(dtoToServiceOrder.vehicle(), currentPrincipalName, dtoToServiceOrder.odometer());
        ReportedIssue reportedIssue = new ReportedIssue(serviceOrder);
        reportedIssue.addDescriptionNote(dtoToServiceOrder.reportedIssue());
        ConditionNote conditionNote = new ConditionNote(serviceOrder, ConditionNoteStage.AT_RECEIPT);
        for (String description : dtoToServiceOrder.conditionNotes()){
            conditionNote.addDescriptionNote(description);
        }
        serviceOrder.addReportedIssue(reportedIssue);
        serviceOrder.addConditionNote(conditionNote);

        serviceOrderRepository.save(serviceOrder);
    }
}
