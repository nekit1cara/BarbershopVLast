package com.example.Barbershop.Service.Admin.Impl.Barbers;


import com.example.Barbershop.DTO.Barbers.*;
import com.example.Barbershop.Entity.Barbers.BarberService;
import com.example.Barbershop.Entity.Barbers.Barbers;
import com.example.Barbershop.Entity.Barbershops.Barbershops;
import com.example.Barbershop.Entity.Services.Services;
import com.example.Barbershop.Enums.Barbers.BarberStatus;
import com.example.Barbershop.Enums.Barbers.BarberType;
import com.example.Barbershop.Exceptions.Exceptions.CustomAlreadyExistException;
import com.example.Barbershop.Exceptions.Exceptions.CustomBarberStatus;
import com.example.Barbershop.Exceptions.Exceptions.CustomConflictException;
import com.example.Barbershop.Exceptions.Exceptions.CustomNotFoundException;
import com.example.Barbershop.Repository.Barbers.BarberServiceRepository;
import com.example.Barbershop.Repository.Barbers.BarbersRepository;
import com.example.Barbershop.Repository.Barbershops.BarbershopsRepository;
import com.example.Barbershop.Repository.Services.ServiceRepository;
import com.example.Barbershop.Service.Admin.Interfaces.Barbers.BarbersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.Duration;
import java.util.List;
import java.util.Optional;


@Service
public class BarberServiceImpl implements BarbersService {

    private final BarbersRepository barbersRepository;

    private final BarberServiceRepository barberServiceRepository;

    private final ServiceRepository serviceRepository;

    private final BarbershopsRepository barbershopsRepository;


    @Autowired
    public BarberServiceImpl(BarbersRepository barbersRepository,
                             BarberServiceRepository barberServiceRepository,
                             ServiceRepository serviceRepository,
                             BarbershopsRepository barbershopsRepository) {
        this.barberServiceRepository = barberServiceRepository;
        this.barbersRepository = barbersRepository;
        this.serviceRepository = serviceRepository;
        this.barbershopsRepository = barbershopsRepository;
    }

    @Override
    //BarberMainInfoDTO
    public ResponseEntity<Page<BarberMainInfoDTO>> getAllBarbers(int page, int size) {

        Pageable pageable = PageRequest.of(page, size);
        Page<Barbers> barbers = barbersRepository.findAll(pageable);

        if (barbers.isEmpty()) {
            throw new CustomNotFoundException("Барберы не найдены.");
        }

        Page<BarberMainInfoDTO> listBarbersDTOPage = barbers.map(BarberMainInfoDTO::fromEntity);

        return ResponseEntity.status(HttpStatus.OK).body(listBarbersDTOPage);
    }

    @Transactional
    @Override
    public ResponseEntity<Page<BarberFullInfoWithServicesDTO>> getBarberById(int page, int size, Long barberId) {
        Barbers barber = barbersRepository.findById(barberId).orElseThrow(() -> new CustomNotFoundException("Барбер :  " + barberId + " не найден."));

        Pageable pageable = PageRequest.of(page, size);
        Page<BarberService> barberService = barberServiceRepository.findByBarbers(barber, pageable);

        Page<BarberFullInfoWithServicesDTO> barberFullInfoDTO = barberService
                .map(bs -> BarberFullInfoWithServicesDTO.fromEntity(barber, bs, bs.getServices()));

//
        return ResponseEntity.status(HttpStatus.OK).body(barberFullInfoDTO);
    }

    @Override
    public ResponseEntity<Page<BarberMainInfoDTO>> getBarbersByStatus(int page, int size, BarberStatus status) {

        Pageable pageable = PageRequest.of(page, size);
        Page<Barbers> barbers = barbersRepository.findByBarberStatus(status, pageable);

        if (barbers.isEmpty()) {
            throw new CustomNotFoundException("Барберы по стататусу : " + status + " не найдены.");
        }

        Page<BarberMainInfoDTO> barbersByStatus = barbers.map(BarberMainInfoDTO::fromEntity);

        return ResponseEntity.status(HttpStatus.OK).body(barbersByStatus);
    }

    @Override
    public ResponseEntity<Page<BarberMainInfoDTO>> getBarbersByType(int page, int size, BarberType type) {

        Pageable pageable = PageRequest.of(page, size);
        Page<Barbers> barbers = barbersRepository.findByBarberType(type, pageable);

        if (barbers.isEmpty()) {
            throw new CustomNotFoundException("Барберы по рангу : " + type + " не найдены.");
        }

        Page<BarberMainInfoDTO> barbersByType = barbers.map(BarberMainInfoDTO::fromEntity);

        return ResponseEntity.status(HttpStatus.OK).body(barbersByType);
    }

    @Override
    public ResponseEntity<BarberMainInfoDTO> getBarberByNameAndSurname(String name, String surname) {

        Barbers barber = barbersRepository.findByBarberNameAndBarberSurname(name, surname)
                .orElseThrow(() -> new CustomNotFoundException("Барбер    : " + name + " " + surname + " не найден."));

        BarberMainInfoDTO barberByParameters = BarberMainInfoDTO.fromEntity(barber);

        return ResponseEntity.status(HttpStatus.OK).body(barberByParameters);
    }

    @Override
    public ResponseEntity<String> createBarber(Barbers barber) {


        if (barbersRepository.existsByBarberNameAndBarberSurnameAndBarberType(barber.getBarberName(), barber.getBarberSurname(), barber.getBarberType())) {
            throw new CustomAlreadyExistException("Барбер :   " + barber.getBarberName() + " " + barber.getBarberSurname() + " уже существует.");
        }

        barbersRepository.save(barber);
        return ResponseEntity.status(HttpStatus.CREATED).body("Барбер : " + barber.getBarberName() + " " + barber.getBarberSurname() + " успешно создан.");

    }


    @Transactional
    @Override
    public ResponseEntity<BarberDTOAddService> addServiceToBarber(Long barberId, Long serviceId,
                                                                  BigDecimal price, Duration duration) {


        Optional<Barbers> barberToFind = Optional.ofNullable(barbersRepository.findById(barberId)
                .orElseThrow(() -> new CustomNotFoundException("Барбер : " + barberId + " не найден.")));

        if (barberToFind.isEmpty()) {
            throw new CustomNotFoundException("Данные барбера : " + barberId + " не указаны.");
        }

        Barbers foundedBarber = barberToFind.get();

        Optional<Services> serviceToFind = Optional.ofNullable(serviceRepository.findById(serviceId)
                .orElseThrow(() -> new CustomNotFoundException("Услуга : " + serviceId + " не найдена.")));

        if (serviceToFind.isEmpty()) {
            throw new CustomNotFoundException("Описание услуги : " + serviceId + " не указано.");
        }

        Services foundedService = serviceToFind.get();

        BarberService barberService = new BarberService();
        barberService.setServiceDurationTime(duration);
        barberService.setServicePrice(price);
        barberService.setBarbers(foundedBarber);
        barberService.setServices(foundedService);

        if (barberService.getServicePrice().compareTo(BigDecimal.ZERO) <= 0) {
            throw new CustomConflictException("Цена за услугу не может быть меньше или равно 0");
        }

        barberServiceRepository.save(barberService);

        BarberDTOAddService dto = BarberDTOAddService.fromEntity(foundedBarber, barberService);

        return ResponseEntity.status(HttpStatus.OK).body(dto);
    }

    @Override
    public ResponseEntity<String> removeServiceFromBarber(Long barberServiceId) {

        Optional<BarberService> barbersServiceToFind = Optional.ofNullable(barberServiceRepository.findById(barberServiceId)
                .orElseThrow(() -> new CustomNotFoundException("Услуга : " + barberServiceId + " не найдена.")));

        if (barbersServiceToFind.isEmpty()) {
            throw new CustomNotFoundException("Данные об услуге : " + barberServiceId + " отсутствуют.");
        }

        BarberService foundedBarberService = barbersServiceToFind.get();
        barberServiceRepository.delete(foundedBarberService);

        return ResponseEntity.status(HttpStatus.OK).body("Услуга " + barberServiceId + " успешно удалена.");
    }

    @Override
    public ResponseEntity<AddBarberToBarbershopDTO> addBarbershopToBarber(Long barberId, Long barbershopId) {

        Optional<Barbers> barberToFind = Optional.ofNullable(barbersRepository.findById(barberId)
                .orElseThrow(() -> new CustomNotFoundException("Барбер : " + barberId + " не найден.")));

        if (barberToFind.isEmpty()) {
            throw new CustomNotFoundException("Данные барбера : " + barberId + " не указаны");
        }

        Barbers currentBarber = barberToFind.get();

        Optional<Barbershops> barbershopToFind = Optional.ofNullable(barbershopsRepository.findById(barbershopId)
                .orElseThrow(() -> new CustomNotFoundException("Барбершоп : " + barbershopId + " не найден.")));

        if (barbershopToFind.isEmpty()) {
            throw new CustomNotFoundException("Данные барбершопа : " + barberId + " не указаны");

        }

        Barbershops currentBarbershop = barbershopToFind.get();
        currentBarber.setBarbershop(currentBarbershop);

        barbersRepository.save(currentBarber);
        barbershopsRepository.save(currentBarbershop);

        AddBarberToBarbershopDTO dto = AddBarberToBarbershopDTO.fromEntity(currentBarber, currentBarbershop);

        return ResponseEntity.status(HttpStatus.OK).body(dto);

    }

    @Override
    public ResponseEntity<List<Barbers>> createBarberList(List<Barbers> barbers) {

        barbers.forEach(barber -> {
            if (barbersRepository.existsByBarberNameAndBarberSurnameAndBarberType(barber.getBarberName(), barber.getBarberSurname(), barber.getBarberType())) {
                throw new CustomAlreadyExistException("Барбер :    " + barber.getBarberName() + " " + barber.getBarberSurname() + " уже существует.");
            }
        });

        barbersRepository.saveAll(barbers);

        return ResponseEntity.status(HttpStatus.CREATED).body(barbers);
    }

    @Override
    public ResponseEntity<String> updateBarberById(Long barberId, Barbers newBarberValues) {

        Optional<Barbers> foundedBarber = Optional.ofNullable(barbersRepository.findById(barberId).orElseThrow(() -> new CustomNotFoundException("Барбер : " + barberId + " не найден.")));

        if (foundedBarber.isEmpty()) {
            throw new CustomNotFoundException("Барбер  : " + barberId + " не найден.");
        }

        Barbers currentBarber = foundedBarber.get();

        if (newBarberValues.getBarberType() != null) {
            currentBarber.setBarberType(newBarberValues.getBarberType());
        }
        if (newBarberValues.getBarberStatus() != null) {
            currentBarber.setBarberStatus(newBarberValues.getBarberStatus());
        }
        if (newBarberValues.getBarberName() != null) {
            currentBarber.setBarberName(newBarberValues.getBarberName());
        }
        if (newBarberValues.getBarberSurname() != null) {
            currentBarber.setBarberSurname(newBarberValues.getBarberSurname());
        }
        if (newBarberValues.getBarberPhone() != null) {
            currentBarber.setBarberPhone(newBarberValues.getBarberPhone());
        }
        if (newBarberValues.getBarberMail() != null) {
            currentBarber.setBarberPhone(newBarberValues.getBarberPhone());
        }

        barbersRepository.save(currentBarber);
        return ResponseEntity.status(HttpStatus.OK).body("Барбер : " + barberId + " успешно обновлен.");
    }

    @Override
    public ResponseEntity<String> updateBarberTypeById(Long barberId, BarberType type) {

        Optional<Barbers> foundedBarber = Optional.ofNullable(barbersRepository.findById(barberId).orElseThrow(() -> new CustomNotFoundException("Барбер : " + barberId + " не найден.")));

        if (foundedBarber.isEmpty()) {
            throw new CustomNotFoundException("Барбер  : " + barberId + " не найден.");
        }

        Barbers currentBarber = foundedBarber.get();
        currentBarber.setBarberType(type);
        barbersRepository.save(currentBarber);
        return ResponseEntity.status(HttpStatus.OK).body("Ранг барбера : " + currentBarber.getBarberName() + " " + currentBarber.getBarberSurname() + " успешно изменен на : " + type);
    }

    @Override
    public ResponseEntity<String> updateBarberStatusById(Long barberId, BarberStatus status) {

        Optional<Barbers> foundedBarber = Optional.ofNullable(barbersRepository.findById(barberId).orElseThrow(() -> new CustomNotFoundException("Барбер : " + barberId + " не найден.")));

        if (foundedBarber.isEmpty()) {
            throw new CustomNotFoundException("Барбер  : " + barberId + " не найден.");
        }

        Barbers currentBarber = foundedBarber.get();
        currentBarber.setBarberStatus(status);
        barbersRepository.save(currentBarber);
        return ResponseEntity.status(HttpStatus.OK).body("Статус барбера : " + currentBarber.getBarberName() + " " + currentBarber.getBarberSurname() + " успешно изменен на : " + status);
    }


    @Transactional
    @Override
    public ResponseEntity<BarberServiceDTO> updateBarberService(Long barberServiceId, BigDecimal newpPrice, Duration newDuration) {

        Optional<BarberService> barberServiceToFind = Optional.ofNullable(barberServiceRepository.findById(barberServiceId)
                .orElseThrow(() -> new CustomNotFoundException("Услуга : " + barberServiceId + " не найдена.")));

        if (barberServiceToFind.isEmpty()) {
            throw new CustomNotFoundException("Информация об услуге : " + barberServiceToFind + " не указана.");
        }

        BarberService foundedBarberService = barberServiceToFind.get();

        if (newDuration != null) {
            foundedBarberService.setServiceDurationTime(newDuration);
        }
        if (newpPrice != null) {
            foundedBarberService.setServicePrice(newpPrice);
        }

        barberServiceRepository.save(foundedBarberService);

        BarberServiceDTO dto = BarberServiceDTO.fromEntity(foundedBarberService);

        return ResponseEntity.status(HttpStatus.OK).body(dto);
        //return ResponseEntity.status(HttpStatus.OK).body("Услуга успешно обновлена.");
    }

    @Transactional
    @Override
    public ResponseEntity<String> deleteBarberById(Long barberId) {

        Optional<Barbers> foundedBarber = Optional.ofNullable(barbersRepository.findById(barberId).orElseThrow(() -> new CustomNotFoundException("Барбер  : " + barberId + " не найден.")));

        if (foundedBarber.isEmpty()) {
            throw new CustomNotFoundException("Барбер  : " + barberId + " не найден.");
        }

        Barbers currentBarber = foundedBarber.get();

        BarberStatus statusCurrentBarber = currentBarber.getBarberStatus();

        switch (statusCurrentBarber) {
            case VACATION -> throw new CustomBarberStatus("Не возможно удалить барбера пока он в отпуске");

            case SICK_LEAVE -> throw new CustomBarberStatus("Не возможно удалить барбера пока он на больничном");
        }

        List<BarberService> barberService = currentBarber.getBarberServices();
        barberServiceRepository.deleteAll(barberService);
        currentBarber.setBarberServices(null);
        barbersRepository.delete(currentBarber);
        return ResponseEntity.status(HttpStatus.OK).body("Барбер : " + barberId + "  успешно удален.");
    }
}
