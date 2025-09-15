package com.example.Barbershop.Controller.User.Appointments;

import com.example.Barbershop.DTO.Appointments.AppointmentDTO;
import com.example.Barbershop.DTO.Appointments.AppointmentDTONEW;
import com.example.Barbershop.Entity.Appointments.Appointments;
import com.example.Barbershop.Service.User.Interfaces.Appointments.UserAppointmentService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ru/appointments")
public class UserAppointmentsController {

    public final UserAppointmentService userAppointmentService;

    @Autowired
    public UserAppointmentsController(UserAppointmentService userAppointmentService) {
        this.userAppointmentService = userAppointmentService;
    }

    @GetMapping
    public ResponseEntity<Page<AppointmentDTONEW>> getAllAppointments(HttpSession session,
                                                                      @RequestParam(defaultValue = "0") int page,
                                                                      @RequestParam(defaultValue = "10") int size) {
        return userAppointmentService.getAllAppointments(session, page, size);
    }

    @GetMapping("/{appointmentId}")
    public ResponseEntity<AppointmentDTONEW> getAppointmentById(HttpSession session,
                                                             @PathVariable Long appointmentId) {
        return userAppointmentService.getAppointmentById(session, appointmentId);
    }

    @GetMapping("/date")
    public ResponseEntity<Page<AppointmentDTONEW>> getAppointmentsByDate(HttpSession session,
                                                                      @RequestParam(defaultValue = "0") int page,
                                                                      @RequestParam(defaultValue = "10") int size,
                                                                      @RequestBody AppointmentDTO date) {
        return userAppointmentService.getAppointmentsByDate(session, page, size, date.getAppointmentDate());
    }

    @GetMapping("/status")
    public ResponseEntity<Page<AppointmentDTONEW>> getAppointmentsByStatus(HttpSession session,
                                                                        @RequestParam(defaultValue = "0") int page,
                                                                        @RequestParam(defaultValue = "10") int size,
                                                                        @RequestBody AppointmentDTO status) {
        return userAppointmentService.getAppointmentsByStatus(session, page, size, status.getStatus());
    }

    @PostMapping("/create")
    public ResponseEntity<AppointmentDTONEW> createAppointment(HttpSession session,
                                                            @RequestBody Appointments appointment) {
        return userAppointmentService.createAppointment(session, appointment);
    }

}
