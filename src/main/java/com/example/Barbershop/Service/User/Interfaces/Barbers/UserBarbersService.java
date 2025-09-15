package com.example.Barbershop.Service.User.Interfaces.Barbers;

import com.example.Barbershop.DTO.Barbers.BarberFullInfoWithServicesDTO;
import com.example.Barbershop.DTO.Barbers.BarberMainInfoDTO;
import com.example.Barbershop.Enums.Barbers.BarberStatus;
import com.example.Barbershop.Enums.Barbers.BarberType;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;

public interface UserBarbersService {

    ResponseEntity<Page<BarberMainInfoDTO>> getAllBarbers(int page, int size);

    ResponseEntity<Page<BarberFullInfoWithServicesDTO>> getBarberById(int page, int size, Long barberId);

    ResponseEntity<Page<BarberMainInfoDTO>> getBarbersByStatus(int page, int size, BarberStatus status);

    ResponseEntity<Page<BarberMainInfoDTO>> getBarbersByType(int page, int size, BarberType type);

    ResponseEntity<BarberMainInfoDTO> getBarberByNameAndSurname(String name, String surname);

}
