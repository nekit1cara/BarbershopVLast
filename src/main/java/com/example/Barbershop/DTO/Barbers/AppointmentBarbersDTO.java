package com.example.Barbershop.DTO.Barbers;

import com.example.Barbershop.Entity.Barbers.Barbers;
import com.example.Barbershop.Enums.Barbers.BarberType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;

@Data
@AllArgsConstructor
@Getter
public class AppointmentBarbersDTO {

    private BarberType barberType;
    private String barberName;
    private String barberSurname;


    public static AppointmentBarbersDTO fromEntity(Barbers barber) {

        return new AppointmentBarbersDTO(
                barber.getBarberType(),
                barber.getBarberName(),
                barber.getBarberSurname()
        );

    }

}
