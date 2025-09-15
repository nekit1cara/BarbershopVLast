package com.example.Barbershop.Entity.Appointments;

import com.example.Barbershop.Enums.Appointments.AppointmentStatus;
import com.example.Barbershop.Enums.Appointments.AppointmentType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class Appointments {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @Column(name = "session_id")
    private String sessionId;

    @Enumerated(EnumType.STRING)
    @Column(name = "appointment_status", nullable = false)
    private AppointmentStatus appointmentStatus;

    @Enumerated(EnumType.STRING)
    @Column(name = "appointment_type", nullable = false)
    private AppointmentType appointmentType;

    @Column(name = "appointment_date", nullable = false)
    private LocalDate appointmentDate;

    @Column(name = "appointment_time", nullable = false)
    private LocalDateTime appointmentTime;

    @Column(name = "appointment_end_time", nullable = false)
    private LocalDateTime appointmentEndTime;

    @Column(name = "appointment_total_price", nullable = false)
    private BigDecimal appointmentTotalPrice;

    @OneToOne
    @JoinColumn(name = "appointment_details_id")
    private AppointmentDetails appointmentDetails;

}
