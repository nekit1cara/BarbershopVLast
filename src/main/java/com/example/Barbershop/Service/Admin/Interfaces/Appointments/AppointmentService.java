package com.example.Barbershop.Service.Admin.Interfaces.Appointments;

import com.example.Barbershop.DTO.Appointments.AppointmentDTONEW;
import com.example.Barbershop.Entity.Appointments.Appointments;
import com.example.Barbershop.Enums.Appointments.AppointmentStatus;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;

import java.time.LocalDate;

public interface AppointmentService {

    ResponseEntity<Page<AppointmentDTONEW>> getAllAppointments(int page, int size);

    ResponseEntity<AppointmentDTONEW> getAppointmentById(Long id);

    ResponseEntity<Page<AppointmentDTONEW>> getAppointmentsByDate(int page, int size, LocalDate date);

    ResponseEntity<Page<AppointmentDTONEW>> getAppointmentsByStatus(int page, int size, AppointmentStatus status);

    ResponseEntity<AppointmentDTONEW> createAppointment(Appointments appointment);

    ResponseEntity<AppointmentDTONEW> updateAppointmentById(Long id, Appointments newAppointmentInfo);

    ResponseEntity<AppointmentDTONEW> updateAppointmentStatusById(Long id, AppointmentStatus status);

    ResponseEntity<String> deleteAppointmentById(Long id);

}
