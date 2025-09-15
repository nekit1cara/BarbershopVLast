package com.example.Barbershop.Entity.Barbers;

import com.example.Barbershop.Entity.Appointments.AppointmentDetails;
import com.example.Barbershop.Entity.Services.Services;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.Duration;
import java.util.List;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class BarberService {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @Column(name = "service_price", nullable = false)
    private BigDecimal servicePrice;

    @Column(name = "service_duration_time")
    private Duration serviceDurationTime;

    @ManyToOne
    @JoinColumn(name = "barbers_id")
    private Barbers barbers;

    @ManyToOne
    @JoinColumn(name = "services_id")
    private Services services;


    @JsonIgnore
    @OneToMany(mappedBy = "barberService", cascade = CascadeType.ALL)
    private List<AppointmentDetails> appointmentDetails;

}
