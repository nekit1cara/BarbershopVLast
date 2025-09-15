package com.example.Barbershop.DTO.Barbershops;

import com.example.Barbershop.Entity.Barbershops.Barbershops;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;

import java.time.LocalTime;

@Data
@AllArgsConstructor
@Getter
public class AppointmentBarbershopDTO {

    private String barberShopAddress;
    private String barberShopPhoneNumber;
    private LocalTime barberShopOpeningTime;
    private LocalTime barberShopClosingTime;


    public static AppointmentBarbershopDTO fromEntity(Barbershops barbershop) {

        return new AppointmentBarbershopDTO(
                barbershop.getAddress(),
                barbershop.getPhone(),
                barbershop.getOpeningTime(),
                barbershop.getClosingTime()
        );

    }

}
