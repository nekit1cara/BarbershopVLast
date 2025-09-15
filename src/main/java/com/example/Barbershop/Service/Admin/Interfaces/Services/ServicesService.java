package com.example.Barbershop.Service.Admin.Interfaces.Services;

import com.example.Barbershop.DTO.Services.ServicesDTO;
import com.example.Barbershop.Entity.Services.Services;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;

public interface ServicesService {


    ResponseEntity<Page<ServicesDTO>> getAllServices(int page, int size);

    ResponseEntity<ServicesDTO> getServiceById(Long serviceId);

    ResponseEntity<ServicesDTO> createService(Services services);

    ResponseEntity<String> updateService(Long serviceId, Services newServiceParameters);

    ResponseEntity<String> deleteServiceById(Long serviceId);

}
