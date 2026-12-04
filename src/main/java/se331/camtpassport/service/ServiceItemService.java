package se331.camtpassport.service;

import se331.camtpassport.entity.ServiceItem;

public interface ServiceItemService {
    ServiceItem save(Long levelId, ServiceItem serviceItem);
    ServiceItem update(Long id, ServiceItem serviceItem);
    void delete(Long id);
}
