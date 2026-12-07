package se331.camtpassport.controller;


import lombok.RequiredArgsConstructor;
import se331.camtpassport.service.ServiceItemService;
import se331.camtpassport.util.LevelMapper;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.DeleteMapping;
import se331.camtpassport.entity.ServiceItem;
@RestController
@RequiredArgsConstructor
public class ServiceItemController {
    final ServiceItemService serviceItemService;

    @PostMapping("/admin/levels/{id}/services")
    ResponseEntity<?> addServiceItem(@RequestBody ServiceItem serviceItem, @PathVariable("id") Long id){
        ServiceItem output = serviceItemService.save(id, serviceItem);
        return ResponseEntity.ok(LevelMapper.INSTANCE.getLevelServiceItemDTO(output));
    }

    @PutMapping("/admin/services/{id}")
    ResponseEntity<?> updateServiceItem(@RequestBody ServiceItem serviceItem, @PathVariable("id") Long id){
        ServiceItem output = serviceItemService.update(id, serviceItem);
        return ResponseEntity.ok(LevelMapper.INSTANCE.getLevelServiceItemDTO(output));
    }

    @DeleteMapping("/admin/services/{id}")
    ResponseEntity<?> deleteServiceItem(@PathVariable("id") Long id){
        serviceItemService.delete(id);
        return ResponseEntity.ok("ServiceItem deleted successfully");
    }
}
