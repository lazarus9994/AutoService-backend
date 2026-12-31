package bg.autoservice.service;


import bg.autoservice.dto.DtoToServiceWork;
import bg.autoservice.dto.ServiceWorkToDto;
import bg.autoservice.enums.OrderStatus;
import bg.autoservice.exception.OrderClosedException;
import bg.autoservice.exception.OrderNotFoundException;
import bg.autoservice.exception.ServiceWorkNotFoundException;
import bg.autoservice.mapper.ServiceWorkMapper;
import bg.autoservice.model.ServiceOrder;
import bg.autoservice.model.ServiceWork;
import bg.autoservice.repository.ServiceOrderRepository;
import bg.autoservice.repository.ServiceWorkRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class ServiceWorkService {

    private final ServiceWorkRepository serviceWorkRepository;
    private final ServiceOrderRepository serviceOrderRepository;
    private final ServiceWorkMapper serviceWorkMapper;

    public ServiceWorkService(ServiceWorkRepository serviceWorkRepository, ServiceOrderRepository serviceOrderRepository, ServiceWorkMapper serviceWorkMapper) {
        this.serviceWorkRepository = serviceWorkRepository;
        this.serviceOrderRepository = serviceOrderRepository;
        this.serviceWorkMapper = serviceWorkMapper;
    }

    @Transactional
    public void addServiceWork(String orderId, DtoToServiceWork dtoToServiceWork) {
        ServiceOrder serviceOrder = serviceOrderRepository.findById(UUID.fromString(orderId)).orElseThrow(() -> new OrderNotFoundException(orderId));

        if (serviceOrder.getOrderStatus() == OrderStatus.CLOSED){
            throw new OrderClosedException();
        }

        serviceWorkRepository.save(serviceWorkMapper.toEntity(dtoToServiceWork, serviceOrder));
    }

    public List<ServiceWorkToDto> getAll(String orderId) {
        return serviceWorkRepository.findAllByServiceOrder_Uuid(UUID.fromString(orderId)).stream().map(serviceWorkMapper::toDto).toList();
    }

    @Transactional
    public void deleteServiceWork(String orderId, String workId) {
        ServiceOrder serviceOrder = serviceOrderRepository.findById(UUID.fromString(orderId)).orElseThrow(() -> new OrderNotFoundException(orderId));

        if (serviceOrder.getOrderStatus() == OrderStatus.CLOSED){
            throw new OrderClosedException();
        }

        ServiceWork serviceWork = serviceWorkRepository.findByUuidAndServiceOrder_Uuid(UUID.fromString(workId), UUID.fromString(orderId)).orElseThrow(() -> new ServiceWorkNotFoundException(workId));
        serviceWorkRepository.delete(serviceWork);
    }
}
