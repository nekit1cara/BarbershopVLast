package com.example.Barbershop.DTO.Barbers;

import com.example.Barbershop.Entity.Barbers.BarberService;
import com.example.Barbershop.Entity.Barbers.Barbers;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;

import java.math.BigDecimal;
import java.time.Duration;

@Data
@AllArgsConstructor
@Getter
public class BarberDTOAddService {

    private Long barberId;

    private Long serviceId;

    private BigDecimal price;

    private Duration duration;


    public static BarberDTOAddService fromEntity(Barbers barber, BarberService barberService) {
        return new BarberDTOAddService(
                barber.getId(),
                barberService.getServices().getId(),
                barberService.getServicePrice(),
                barberService.getServiceDurationTime()
        );
    }


}
