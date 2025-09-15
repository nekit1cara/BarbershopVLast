package com.example.Barbershop.Entity.Clients;

import com.example.Barbershop.Entity.Appointments.AppointmentDetails;
import com.example.Barbershop.Enums.Clients.ClientsStatus;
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
public class Clients {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(name = "client_status")
    private ClientsStatus clientStatus;

    @Column(name = "client_name")
    private String clientName;

    @Column(name = "client_surname")
    private String clientSurname;

    @Column(name = "client_phone")
    private String clientPhone;

    @Column(name = "client_mail")
    private String clientMail;

    @Column(name = "client_visitation")
    private Integer clientVisitation;


    @JsonIgnore
    @OneToMany(mappedBy = "clients", cascade = CascadeType.ALL)
    private List<AppointmentDetails> appointmentDetails;

}
