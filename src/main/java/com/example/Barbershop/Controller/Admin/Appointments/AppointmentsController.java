package com.example.Barbershop.Controller.Admin.Appointments;

import com.example.Barbershop.DTO.Appointments.AppointmentDTO;
import com.example.Barbershop.DTO.Appointments.AppointmentDTONEW;
import com.example.Barbershop.Entity.Appointments.Appointments;
import com.example.Barbershop.Service.Admin.Interfaces.Appointments.AppointmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ru/admin/appointments")
public class AppointmentsController {

    public final AppointmentService appointmentService;

    @Autowired
    public AppointmentsController(AppointmentService appointmentService) {
        this.appointmentService = appointmentService;
    }

    @GetMapping
    @PreAuthorize("hasAnyAuthority('ADMIN' , 'MODERATOR' , 'CHIEF_ADMIN')")
    public ResponseEntity<Page<AppointmentDTONEW>> getAllAppointments(@RequestParam(defaultValue = "0") int page,
                                                                      @RequestParam(defaultValue = "10") int size) {
        return appointmentService.getAllAppointments(page, size);
    }

    @GetMapping("/{appointmentId}")
    @PreAuthorize("hasAnyAuthority('ADMIN' , 'MODERATOR' , 'CHIEF_ADMIN')")
    public ResponseEntity<AppointmentDTONEW> getAppointmentById(@PathVariable Long appointmentId) {
        return appointmentService.getAppointmentById(appointmentId);
    }

    @GetMapping("/date")
    @PreAuthorize("hasAnyAuthority('ADMIN' , 'MODERATOR' , 'CHIEF_ADMIN')")
    public ResponseEntity<Page<AppointmentDTONEW>> getAppointmentsByDate(@RequestParam(defaultValue = "0") int page,
                                                                      @RequestParam(defaultValue = "10") int size,
                                                                      @RequestBody AppointmentDTO date) {
        return appointmentService.getAppointmentsByDate(page, size, date.getAppointmentDate());
    }

    @GetMapping("/status")
    @PreAuthorize("hasAnyAuthority('ADMIN' , 'MODERATOR' , 'CHIEF_ADMIN')")
    public ResponseEntity<Page<AppointmentDTONEW>> getAppointmentsByStatus(@RequestParam(defaultValue = "0") int page,
                                                                        @RequestParam(defaultValue = "10") int size,
                                                                        @RequestBody AppointmentDTO status) {
        return appointmentService.getAppointmentsByStatus(page, size, status.getStatus());
    }

    @PostMapping("/create")
    @PreAuthorize("hasAnyAuthority('ADMIN' , 'CHIEF_ADMIN')")
    public ResponseEntity<AppointmentDTONEW> createAppointment(@RequestBody Appointments appointment) {
        return appointmentService.createAppointment(appointment);
    }

    @PutMapping("/update/{appointmentId}")
    @PreAuthorize("hasAnyAuthority('ADMIN' , 'CHIEF_ADMIN')")
    public ResponseEntity<AppointmentDTONEW> updateAppointmentById(@PathVariable Long appointmentId,
                                                                @RequestBody Appointments newAppointmentInfo) {
        return appointmentService.updateAppointmentById(appointmentId, newAppointmentInfo);
    }

    @PutMapping("/update/status/{appointmentId}")
    @PreAuthorize("hasAnyAuthority('ADMIN' , 'CHIEF_ADMIN')")
    public ResponseEntity<AppointmentDTONEW> updateAppointmentStatusById(@PathVariable Long appointmentId,
                                                                      @RequestBody AppointmentDTO status) {
        return appointmentService.updateAppointmentStatusById(appointmentId, status.getStatus());
    }

    @DeleteMapping("/delete/{appointmentId}")
    @PreAuthorize("hasAnyAuthority('ADMIN' , 'CHIEF_ADMIN')")
    public ResponseEntity<String> deleteAppointmentById(@PathVariable Long appointmentId) {
        return appointmentService.deleteAppointmentById(appointmentId);
    }
}
