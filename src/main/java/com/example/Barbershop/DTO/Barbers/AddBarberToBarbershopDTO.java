package com.example.Barbershop.DTO.Barbers;

import com.example.Barbershop.Entity.Barbers.Barbers;
import com.example.Barbershop.Entity.Barbershops.Barbershops;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
public class AddBarberToBarbershopDTO {

    private Long barberId;

    private Long barbershopId;


    public static AddBarberToBarbershopDTO fromEntity(Barbers barber, Barbershops barbershop) {

        return new AddBarberToBarbershopDTO(
                barber.getId(),
                barbershop.getId()
        );

    }

}
