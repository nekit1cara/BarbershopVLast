package com.example.Barbershop.Controller.User.Services;

import com.example.Barbershop.DTO.Services.ServicesDTO;
import com.example.Barbershop.Service.User.Interfaces.Services.UserServicesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ru/services")
public class UserServicesController {

    private final UserServicesService userServicesService;


    @Autowired
    public UserServicesController(UserServicesService userServicesService) {
        this.userServicesService = userServicesService;
    }


    @GetMapping
    public ResponseEntity<Page<ServicesDTO>> getAllServices(@RequestParam(defaultValue = "0") int page,
                                                            @RequestParam(defaultValue = "10") int size) {
        return userServicesService.getAllServices(page, size);
    }

    @GetMapping("/{serviceId}")
    public ResponseEntity<ServicesDTO> getServiceById(@PathVariable Long serviceId) {
        return userServicesService.getServiceById(serviceId);
    }

}
