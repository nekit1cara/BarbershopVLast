package com.example.Barbershop.Repository.Appointments;

import com.example.Barbershop.Entity.Appointments.Appointments;
import com.example.Barbershop.Entity.Barbers.BarberService;
import com.example.Barbershop.Enums.Appointments.AppointmentStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Optional;

public interface AppointmentsRepository extends JpaRepository<Appointments, Long> {

    Page<Appointments> findByAppointmentDate(LocalDate date, Pageable pageable);

    Page<Appointments> findByAppointmentStatus(AppointmentStatus status, Pageable pageable);

    boolean existsByAppointmentTimeAndAppointmentDetails_BarberService_Barbers_BarberSurname(LocalDateTime time, String barberSurname);

    boolean existsByAppointmentDetails_BarberServiceAndAppointmentTimeLessThanAndAppointmentEndTimeGreaterThan(
            BarberService barberService,
            LocalDateTime newEnd,
            LocalDateTime newStart
    );



    Page<Appointments> findAllBySessionId(String sessionId, Pageable pageable);

    Optional<Appointments> findBySessionIdAndId(String sessionId, Long id);

    Page<Appointments> findBySessionIdAndAppointmentDate(String sessionId,LocalDate date, Pageable pageable);

    Page<Appointments> findBySessionIdAndAppointmentStatus(String sessionId,AppointmentStatus status, Pageable pageable);



}
