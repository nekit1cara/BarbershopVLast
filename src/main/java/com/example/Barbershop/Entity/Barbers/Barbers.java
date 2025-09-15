package com.example.Barbershop.Entity.Barbers;

import com.example.Barbershop.Entity.Barbershops.Barbershops;
import com.example.Barbershop.Enums.Barbers.BarberStatus;
import com.example.Barbershop.Enums.Barbers.BarberType;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class Barbers {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(name = "barber_type", nullable = false)
    private BarberType barberType;

    @Enumerated(EnumType.STRING)
    @Column(name = "barber_status", nullable = false)
    private BarberStatus barberStatus;

    @Column(name = "barber_name", nullable = false)
    private String barberName;

    @Column(name = "barber_surname", nullable = false)
    private String barberSurname;

    @Column(name = "barber_phone", nullable = false)
    private String barberPhone;

    @Column(name = "barber_mail")
    private String barberMail;

    @JsonIgnore
    @OneToMany(mappedBy = "barbers", cascade = CascadeType.ALL)
    private List<BarberService> barberServices;

    @ManyToOne
    @JoinColumn(name = "barbershop_id")
    private Barbershops barbershop;


}
