package bg.autoservice.service;


import bg.autoservice.dto.CompleteOrderRequest;
import bg.autoservice.dto.DtoToServiceOrder;
import bg.autoservice.dto.ServiceOrderDetailsDto;
import bg.autoservice.dto.ServiceOrderToDto;
import bg.autoservice.enums.ConditionNoteStage;
import bg.autoservice.enums.OrderStatus;
import bg.autoservice.exception.OrderNotFoundException;
import bg.autoservice.exception.VehicleNotFoundException;
import bg.autoservice.mapper.ServiceOrderMapper;
import bg.autoservice.model.ConditionNote;
import bg.autoservice.model.ReportedIssue;
import bg.autoservice.model.ServiceOrder;
import bg.autoservice.model.Vehicle;
import bg.autoservice.repository.ServiceOrderRepository;
import bg.autoservice.repository.VehicleRepository;
import org.springframework.transaction.annotation.Transactional;
import jakarta.validation.Valid;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class ServiceOrderService {

    private final ServiceOrderRepository serviceOrderRepository;
    private final VehicleRepository vehicleRepository;
    private final ServiceOrderMapper serviceOrderMapper;


    public ServiceOrderService(ServiceOrderRepository serviceOrderRepository, VehicleRepository vehicleRepository, ServiceOrderMapper serviceOrderMapper){
        this.serviceOrderRepository = serviceOrderRepository;
        this.vehicleRepository = vehicleRepository;
        this.serviceOrderMapper = serviceOrderMapper;
    }


    public List<ServiceOrderToDto> getAllServiceOrders() {
        return serviceOrderRepository.findAll().stream().map(serviceOrderMapper::toDto).toList();
    }

    public List<ServiceOrderToDto> getOrdersByVin(String vin) {
        return serviceOrderRepository.findAllByVehicle_Vin(vin).orElseThrow(() -> new OrderNotFoundException(vin)).stream().map(serviceOrderMapper::toDto).toList();
    }

    @Transactional
    public void addOrder(@Valid DtoToServiceOrder dtoToServiceOrder, String currentPrincipalName) {
        String vin = dtoToServiceOrder.vehicleVin();
        Vehicle vehicle = vehicleRepository.findVehicleByVin(vin).orElseThrow(() -> new VehicleNotFoundException(vin));

        ServiceOrder serviceOrder = serviceOrderMapper.toEntity(dtoToServiceOrder, vehicle, currentPrincipalName);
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

    @Transactional(readOnly = true)
    public ServiceOrderDetailsDto getOrderById(String uuid) {
        return serviceOrderMapper.toDetailsDto(serviceOrderRepository.findById(UUID.fromString(uuid)).orElseThrow(() -> new OrderNotFoundException(uuid)));
    }

    @Transactional
    public void completeOrder(String orderId, CompleteOrderRequest request) {
        ServiceOrder serviceOrder = serviceOrderRepository.findById(UUID.fromString(orderId)).orElseThrow(() -> new OrderNotFoundException(orderId));

        if (serviceOrder.getOrderStatus() == OrderStatus.CLOSED) {
            return;
        }

        ConditionNote conditionNote = new ConditionNote(serviceOrder, ConditionNoteStage.AT_HANDOVER);
        conditionNote.addDescriptionNote(request.handoverNote());
        serviceOrder.addConditionNote(conditionNote);
        serviceOrder.setCompletedAt(LocalDateTime.now());
        serviceOrder.setOrderStatus(OrderStatus.CLOSED);

    }
}
