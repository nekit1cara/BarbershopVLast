package com.example.Barbershop.Entity.Appointments;

import com.example.Barbershop.Entity.Barbers.BarberService;
import com.example.Barbershop.Entity.Clients.Clients;
import com.example.Barbershop.Entity.Payments.Payments;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class AppointmentDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @JsonIgnore
    @OneToOne(mappedBy = "appointmentDetails", cascade = CascadeType.ALL)
    private Appointments appointments;

    @ManyToOne
    @JoinColumn(name = "barberService_id")
    private BarberService barberService;

    @ManyToOne
    @JoinColumn(name = "clients_id")
    private Clients clients;

    @OneToOne
    @JoinColumn(name = "payments_id")
    private Payments payments;


}
