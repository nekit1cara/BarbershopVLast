package com.example.Barbershop.DTO.Barbers;

import com.example.Barbershop.Entity.Barbers.BarberService;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;

import java.math.BigDecimal;
import java.time.Duration;

@Data
@AllArgsConstructor
@Getter
public class BarberServiceDTO {

    private Long barberId;

    private Long serviceId;

    private String serviceName;

    private String serviceDescription;

    private BigDecimal servicePrice;

    private Duration serviceDuration;


    public static BarberServiceDTO fromEntity(BarberService barberService) {

        return new BarberServiceDTO(
                barberService.getBarbers().getId(),
                barberService.getServices().getId(),
                barberService.getServices().getServiceName(),
                barberService.getServices().getServiceDescription(),
                barberService.getServicePrice(),
                barberService.getServiceDurationTime()
        );

    }


}
