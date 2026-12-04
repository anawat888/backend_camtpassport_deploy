package se331.camtpassport.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import se331.camtpassport.dao.LevelDao;
import se331.camtpassport.dao.ServiceItemDao;
import se331.camtpassport.entity.Level;
import se331.camtpassport.entity.ServiceItem;


@Service
@RequiredArgsConstructor
public class ServiceItemServiceImpl implements ServiceItemService {
    final LevelDao levelDao;
    final ServiceItemDao serviceItemDao;

    @Override
    @Transactional
    public ServiceItem save(Long levelId, ServiceItem serviceItem) {
        Level level = levelDao.findById(levelId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Level not found"));

        serviceItem.setLevel(level);
        level.getServiceItems().add(serviceItem);
        return serviceItemDao.save(serviceItem);
    }

    @Override
    @Transactional
    public ServiceItem update(Long id, ServiceItem serviceItem) {
        ServiceItem output = serviceItemDao.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "ServiceItem not found"));

        output.setName(serviceItem.getName());
        output.setDescription(serviceItem.getDescription());

        return serviceItemDao.save(output);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        ServiceItem output = serviceItemDao.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "ServiceItem not found"));

        serviceItemDao.delete(output);
    }
}
