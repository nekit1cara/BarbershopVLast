package com.example.Barbershop.DTO.Barbers;

import com.example.Barbershop.DTO.Barbershops.BarbershopsDTO;
import com.example.Barbershop.Entity.Barbers.BarberService;
import com.example.Barbershop.Entity.Barbers.Barbers;
import com.example.Barbershop.Entity.Services.Services;
import com.example.Barbershop.Entity.Barbershops.Barbershops;
import com.example.Barbershop.Enums.Barbers.BarberStatus;
import com.example.Barbershop.Enums.Barbers.BarberType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.Duration;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
public class BarberFullInfoWithServicesDTO {

    private BarberStatus barberStatus;
    private BarberType barberType;
    private String barberName;
    private String barberSurname;
    private String barberPhone;
    private String barberMail;
    private String serviceName;
    private String serviceDescription;
    private BigDecimal servicePrice;
    private Duration serviceDurationTime;

    private BarbershopsDTO barbershopsDTO;

    public static BarberFullInfoWithServicesDTO fromEntity(Barbers barbers, BarberService barberService, Services services) {

        Barbershops barbershop = barbers.getBarbershop();

        return new  BarberFullInfoWithServicesDTO(
                barbers.getBarberStatus(),
                barbers.getBarberType(),
                barbers.getBarberName(),
                barbers.getBarberSurname(),
                barbers.getBarberPhone(),
                barbers.getBarberMail(),
                services.getServiceName(),
                services.getServiceDescription(),
                barberService.getServicePrice(),
                barberService.getServiceDurationTime(),
                barbershop != null ? BarbershopsDTO.fromEntity(barbershop) : null
        );

    }


}
