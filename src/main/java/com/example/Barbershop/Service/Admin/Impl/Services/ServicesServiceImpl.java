package com.example.Barbershop.Service.Admin.Impl.Services;

import com.example.Barbershop.DTO.Services.ServicesDTO;
import com.example.Barbershop.Entity.Services.Services;
import com.example.Barbershop.Exceptions.Exceptions.CustomAlreadyExistException;
import com.example.Barbershop.Exceptions.Exceptions.CustomNotFoundException;
import com.example.Barbershop.Repository.Services.ServiceRepository;
import com.example.Barbershop.Service.Admin.Interfaces.Services.ServicesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ServicesServiceImpl implements ServicesService {

    private final ServiceRepository serviceRepository;


    @Autowired
    public ServicesServiceImpl(ServiceRepository serviceRepository) {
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

    @Override
    public ResponseEntity<ServicesDTO> createService(Services services) {


        if (serviceRepository.existsByServiceName(services.getServiceName())) {
            throw new CustomAlreadyExistException("Service " + services.getServiceName() + " already exist.");
        }

        serviceRepository.save(services);

        ServicesDTO servicesDTO = ServicesDTO.fromEntity(services);

        return ResponseEntity.status(HttpStatus.CREATED).body(servicesDTO);

    }

    @Override
    public ResponseEntity<String> updateService(Long serviceId, Services newServiceParameters) {

        Optional<Services> foundedService = Optional.ofNullable(serviceRepository.findById(serviceId)
                .orElseThrow(() -> new CustomNotFoundException("Услуга  : " + serviceId + " не найденa.")));

        if (foundedService.isEmpty()) {
            throw new CustomNotFoundException("Услуга  : " + serviceId + " не найденa.");
        }

        Services currentService = foundedService.get();

        if (newServiceParameters.getServiceName() != null) {
            currentService.setServiceName(newServiceParameters.getServiceName());
        }
        if (newServiceParameters.getServiceDescription() != null) {
            currentService.setServiceDescription(newServiceParameters.getServiceDescription());
        }

        serviceRepository.save(currentService);
        return ResponseEntity.status(HttpStatus.OK).body("Услуга успешно обновлена");
    }

    @Override
    public ResponseEntity<String> deleteServiceById(Long serviceId) {

        Optional<Services> serviceToFind = Optional.ofNullable(serviceRepository.findById(serviceId)
                .orElseThrow(() -> new CustomNotFoundException("Услуга : " + serviceId + " не найдена.")));

        if (serviceToFind.isEmpty()) {
            throw new CustomNotFoundException("Услуга : " + serviceId + " не найдена.");
        }

        Services foundedService = serviceToFind.get();
        serviceRepository.delete(foundedService);

        return ResponseEntity.status(HttpStatus.OK).body("Услуга" + serviceId + " успешно удалена.");

    }


}
