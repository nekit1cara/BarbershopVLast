package com.example.Barbershop.Service.Admin.Interfaces.Barbers;

import com.example.Barbershop.DTO.Barbers.*;
import com.example.Barbershop.Entity.Barbers.Barbers;
import com.example.Barbershop.Enums.Barbers.BarberStatus;
import com.example.Barbershop.Enums.Barbers.BarberType;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;

import java.math.BigDecimal;
import java.time.Duration;
import java.util.List;

public interface BarbersService {

    //
    ResponseEntity<Page<BarberMainInfoDTO>> getAllBarbers(int page, int size);

    ResponseEntity<Page<BarberFullInfoWithServicesDTO>> getBarberById(int page, int size, Long barberId);

    ResponseEntity<Page<BarberMainInfoDTO>> getBarbersByStatus(int page, int size, BarberStatus status);

    ResponseEntity<Page<BarberMainInfoDTO>> getBarbersByType(int page, int size, BarberType type);

    ResponseEntity<BarberMainInfoDTO> getBarberByNameAndSurname(String name, String surname);

    ResponseEntity<String> createBarber(Barbers barber);


    ResponseEntity<BarberDTOAddService> addServiceToBarber(Long barber, Long service,
                                                           BigDecimal price, Duration duration);


    ResponseEntity<String> removeServiceFromBarber(Long barberServiceId);

    ResponseEntity<AddBarberToBarbershopDTO> addBarbershopToBarber(Long barberId, Long barbershopId);

    ResponseEntity<List<Barbers>> createBarberList(List<Barbers> barbers);

    ResponseEntity<String> updateBarberById(Long barberId, Barbers newBarberValues);

    ResponseEntity<String> updateBarberTypeById(Long barberId, BarberType type);

    ResponseEntity<String> updateBarberStatusById(Long barberId, BarberStatus status);


    ResponseEntity<BarberServiceDTO> updateBarberService(Long barberServiceId, BigDecimal newpPrice, Duration newDuration);

    ResponseEntity<String> deleteBarberById(Long barberId);

}
