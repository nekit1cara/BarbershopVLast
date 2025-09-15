package com.example.Barbershop.Repository.Appointments;

import com.example.Barbershop.Entity.Appointments.AppointmentDetails;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AppointmentDetailsRepository extends JpaRepository<AppointmentDetails, Long> {
}
