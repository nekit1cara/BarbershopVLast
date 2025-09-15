package com.example.Barbershop.Service.User.Interfaces.Services;

import com.example.Barbershop.DTO.Services.ServicesDTO;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;

public interface UserServicesService {


    ResponseEntity<Page<ServicesDTO>> getAllServices(int page, int size);

    ResponseEntity<ServicesDTO> getServiceById(Long serviceId);

}
