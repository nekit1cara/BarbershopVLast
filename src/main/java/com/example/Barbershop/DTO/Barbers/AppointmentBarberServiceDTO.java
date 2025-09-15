package com.example.Barbershop.DTO.Barbers;

import com.example.Barbershop.Entity.Barbers.BarberService;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.Duration;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
public class AppointmentBarberServiceDTO {

    private Duration appointmentDurationTime;


    public static AppointmentBarberServiceDTO fromEntity(BarberService barberService) {


        return new AppointmentBarberServiceDTO(
                barberService.getServiceDurationTime()
        );

    }

}
