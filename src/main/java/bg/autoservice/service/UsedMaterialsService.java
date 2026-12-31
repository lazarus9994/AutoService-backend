package bg.autoservice.service;


import bg.autoservice.dto.DtoToUsedMaterials;
import bg.autoservice.dto.UsedMaterialsToDto;
import bg.autoservice.enums.OrderStatus;
import bg.autoservice.exception.MaterialNotFoundException;
import bg.autoservice.exception.OrderClosedException;
import bg.autoservice.exception.OrderNotFoundException;
import bg.autoservice.mapper.UsedMaterialsMapper;
import bg.autoservice.model.ServiceOrder;
import bg.autoservice.model.UsedMaterials;
import bg.autoservice.repository.ServiceOrderRepository;
import bg.autoservice.repository.UsedMaterialsRepository;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class UsedMaterialsService {

    private final UsedMaterialsRepository usedMaterialsRepository;
    private final ServiceOrderRepository serviceOrderRepository;
    private final UsedMaterialsMapper usedMaterialsMapper;

    public UsedMaterialsService(UsedMaterialsRepository usedMaterialsRepository, ServiceOrderRepository serviceOrderRepository, UsedMaterialsMapper usedMaterialsMapper) {
        this.usedMaterialsRepository = usedMaterialsRepository;
        this.serviceOrderRepository = serviceOrderRepository;
        this.usedMaterialsMapper = usedMaterialsMapper;
    }

    public List<UsedMaterialsToDto> getAll(String orderId) {
        return usedMaterialsRepository.findAllByServiceOrder_Uuid(UUID.fromString(orderId)).stream().map(usedMaterialsMapper::toDto).toList();
    }

    @Transactional
    public void addMaterials(String orderId, @Valid DtoToUsedMaterials dtoToUsedMaterials) {
        ServiceOrder serviceOrder = serviceOrderRepository.findById(UUID.fromString(orderId)).orElseThrow(() -> new OrderNotFoundException(orderId));

        if (serviceOrder.getOrderStatus() == OrderStatus.CLOSED){
            throw new OrderClosedException();
        }

        UsedMaterials usedMaterials = usedMaterialsMapper.toEntity(dtoToUsedMaterials, serviceOrder);
        usedMaterialsRepository.save(usedMaterials);
    }

    @Transactional
    public void removeMaterials(String orderId, String materialId) {
        ServiceOrder serviceOrder = serviceOrderRepository.findById(UUID.fromString(orderId)).orElseThrow(() -> new OrderNotFoundException(orderId));

        if (serviceOrder.getOrderStatus() == OrderStatus.CLOSED){
            throw new OrderClosedException();
        }

        UsedMaterials usedMaterials = usedMaterialsRepository.findByUuidAndServiceOrder_Uuid(UUID.fromString(materialId), UUID.fromString(orderId)).orElseThrow(() -> new MaterialNotFoundException(materialId));
        usedMaterialsRepository.delete(usedMaterials);
    }
}
