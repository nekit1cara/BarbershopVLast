package com.example.Barbershop.Controller.Admin.Services;

import com.example.Barbershop.DTO.Services.ServicesDTO;
import com.example.Barbershop.Entity.Services.Services;
import com.example.Barbershop.Service.Admin.Interfaces.Services.ServicesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ru/admin/services")
public class ServicesController {

    private final ServicesService servicesService;


    @Autowired
    public ServicesController(ServicesService servicesService) {
        this.servicesService = servicesService;
    }


    @GetMapping
    @PreAuthorize("hasAnyAuthority('ADMIN' , 'MODERATOR' , 'CHIEF_ADMIN')")
    public ResponseEntity<Page<ServicesDTO>> getAllServices(@RequestParam(defaultValue = "0") int page,
                                                         @RequestParam(defaultValue = "10") int size) {
        return servicesService.getAllServices(page, size);
    }

    @GetMapping("/{serviceId}")
    @PreAuthorize("hasAnyAuthority('ADMIN' , 'MODERATOR' , 'CHIEF_ADMIN')")
    public ResponseEntity<ServicesDTO> getServiceById(@PathVariable Long serviceId) {
        return servicesService.getServiceById(serviceId);
    }

    @PostMapping("/create")
    @PreAuthorize("hasAnyAuthority('ADMIN' , 'MODERATOR' , 'CHIEF_ADMIN')")
    public ResponseEntity<ServicesDTO> createService(@RequestBody Services services) {
        return servicesService.createService(services);
    }

    @PutMapping("/update/{serviceId}")
    @PreAuthorize("hasAnyAuthority('ADMIN' , 'MODERATOR' , 'CHIEF_ADMIN')")
    public ResponseEntity<String> updateServiceById(@PathVariable Long serviceId, @RequestBody Services newServiceValues) {
        return servicesService.updateService(serviceId, newServiceValues);
    }

    @DeleteMapping("/delete/{serviceId}")
    @PreAuthorize("hasAnyAuthority('ADMIN' , 'MODERATOR' , 'CHIEF_ADMIN')")
    public ResponseEntity<String> deleteServiceById(@PathVariable Long serviceId) {
        return servicesService.deleteServiceById(serviceId);
    }

}
