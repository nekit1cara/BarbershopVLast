package com.example.Barbershop.Service.User.Impl.Services;

import com.example.Barbershop.DTO.Services.ServicesDTO;
import com.example.Barbershop.Entity.Services.Services;
import com.example.Barbershop.Exceptions.Exceptions.CustomNotFoundException;
import com.example.Barbershop.Repository.Services.ServiceRepository;
import com.example.Barbershop.Service.User.Interfaces.Services.UserServicesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserServicesServiceImpl implements UserServicesService {

    private final ServiceRepository serviceRepository;


    @Autowired
    public UserServicesServiceImpl(ServiceRepository serviceRepository) {
        this.serviceRepository = serviceRepository;
    }


    @Override
    public ResponseEntity<Page<ServicesDTO>> getAllServices(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Services> services = serviceRepository.findAll(pageable);

        Page<ServicesDTO> servicesDTO = services.map(ServicesDTO::fromEntity);

        return ResponseEntity.status(HttpStatus.OK).body(servicesDTO);
    }

    @Override
    public ResponseEntity<ServicesDTO> getServiceById(Long serviceId) {

        Optional<Services> serviceToFind = Optional.ofNullable(serviceRepository.findById(serviceId)
                .orElseThrow(() -> new CustomNotFoundException("Услуга : " + serviceId + " не найдена.")));

        if (serviceToFind.isEmpty()) {
            throw new CustomNotFoundException("Услуга : " + serviceId + " не найдена.");
        }

        Services service = serviceToFind.get();
        ServicesDTO servicesDTO = ServicesDTO.fromEntity(service);

        return ResponseEntity.status(HttpStatus.OK).body(servicesDTO);
    }

}
