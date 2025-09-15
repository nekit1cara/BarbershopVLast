package com.example.Barbershop.Entity.Barbershops;

import com.example.Barbershop.Entity.Barbers.Barbers;
import com.example.Barbershop.Enums.Barbershops.BarberShopStatus;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalTime;
import java.util.List;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class Barbershops {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private BarberShopStatus barberShopStatus;

    private String address;

    private String phone;

    private LocalTime openingTime;

    private LocalTime closingTime;

    @JsonIgnore
    @OneToMany(mappedBy = "barbershop", cascade = CascadeType.ALL)
    private List<Barbers> barbers;

}
