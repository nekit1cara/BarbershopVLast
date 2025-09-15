package com.example.Barbershop.DTO.Barbershops;

import com.example.Barbershop.Entity.Barbershops.Barbershops;
import com.example.Barbershop.Enums.Barbershops.BarberShopStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
public class BarbershopsDTO {

    private BarberShopStatus barberShopStatus;

    private String address;

    private String phone;

    private LocalTime openingTime;

    private LocalTime closingTime;

    public static BarbershopsDTO fromEntity(Barbershops barbershops) {


        return new BarbershopsDTO(
                barbershops.getBarberShopStatus(),
                barbershops.getAddress(),
                barbershops.getPhone(),
                barbershops.getOpeningTime(),
                barbershops.getClosingTime()
        );

    }

}
