package se331.camtpassport.dao;

import se331.camtpassport.entity.ServiceItem;
import java.util.Optional;


public interface ServiceItemDao {
    ServiceItem save(ServiceItem serviceItem);
    void delete(ServiceItem serviceItem);
    Optional<ServiceItem> findById(Long id);
}
