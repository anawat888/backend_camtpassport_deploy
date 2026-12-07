package se331.camtpassport.dao;

import se331.camtpassport.entity.ServiceItem;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import java.util.Optional;
import se331.camtpassport.repository.ServiceItemRepository;
@Repository
@RequiredArgsConstructor
public class ServiceItemDaoImpl implements ServiceItemDao {
    final ServiceItemRepository serviceItemRepository;

    @Override
    public ServiceItem save(ServiceItem serviceItem) {
        return serviceItemRepository.save(serviceItem);
    }

    @Override
    public void delete(ServiceItem serviceItem) {
        serviceItemRepository.delete(serviceItem);
    }

    @Override
    public Optional<ServiceItem> findById(Long id) {
        return serviceItemRepository.findById(id);
    }
}
