package com.example.Barbershop.DTO.Barbers;

import com.example.Barbershop.Entity.Barbers.Barbers;
import com.example.Barbershop.Enums.Barbers.BarberStatus;
import com.example.Barbershop.Enums.Barbers.BarberType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;


@Data
@AllArgsConstructor
@Getter
public class BarberMainInfoDTO {

    private String barberName;

    private String barberSurname;

    private BarberType barberType;

    private BarberStatus barberStatus;


    public static BarberMainInfoDTO fromEntity(Barbers barber) {

        return new BarberMainInfoDTO(
                barber.getBarberName(),
                barber.getBarberSurname(),
                barber.getBarberType(),
                barber.getBarberStatus()
        );
    }

}
