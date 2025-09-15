package com.example.Barbershop.Service.User.Interfaces.Appointments;

import com.example.Barbershop.DTO.Appointments.AppointmentDTO;
import com.example.Barbershop.DTO.Appointments.AppointmentDTONEW;
import com.example.Barbershop.Entity.Appointments.Appointments;
import com.example.Barbershop.Enums.Appointments.AppointmentStatus;
import jakarta.servlet.http.HttpSession;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;

import java.time.LocalDate;

public interface UserAppointmentService {

    ResponseEntity<Page<AppointmentDTONEW>> getAllAppointments(HttpSession session, int page, int size);

    ResponseEntity<AppointmentDTONEW> getAppointmentById(HttpSession session, Long id);

    ResponseEntity<Page<AppointmentDTONEW>> getAppointmentsByDate(HttpSession session, int page, int size, LocalDate date);

    ResponseEntity<Page<AppointmentDTONEW>> getAppointmentsByStatus(HttpSession session, int page, int size, AppointmentStatus status);

    ResponseEntity<AppointmentDTONEW> createAppointment(HttpSession session, Appointments appointment);

}
