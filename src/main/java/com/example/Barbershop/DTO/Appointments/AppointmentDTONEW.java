package com.example.Barbershop.DTO.Appointments;

import com.example.Barbershop.DTO.Barbers.AppointmentBarberServiceDTO;
import com.example.Barbershop.DTO.Barbers.AppointmentBarbersDTO;
import com.example.Barbershop.DTO.Barbershops.AppointmentBarbershopDTO;
import com.example.Barbershop.DTO.Clients.AppointmentClientsDTO;
import com.example.Barbershop.DTO.Payments.AppointmentPaymentsDTO;
import com.example.Barbershop.DTO.Services.AppointmentServiceDTO;
import com.example.Barbershop.Entity.Appointments.Appointments;
import com.example.Barbershop.Entity.Barbers.BarberService;
import com.example.Barbershop.Entity.Barbers.Barbers;
import com.example.Barbershop.Entity.Barbershops.Barbershops;
import com.example.Barbershop.Entity.Clients.Clients;
import com.example.Barbershop.Entity.Payments.Payments;
import com.example.Barbershop.Entity.Services.Services;
import com.example.Barbershop.Enums.Appointments.AppointmentStatus;
import com.example.Barbershop.Enums.Appointments.AppointmentType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@Getter
public class AppointmentDTONEW {

    private AppointmentStatus appointmentStatus;
    private AppointmentType appointmentType;
    private LocalDate appointmentDate;
    private LocalDateTime appointmentTime;
    private LocalDateTime appointmentEndTime;
    private AppointmentBarberServiceDTO appointmentBarberServiceDTO;
    private BigDecimal appointmentTotalPrice;

    private AppointmentServiceDTO appointmentServiceDTO;

        private AppointmentBarbershopDTO appointmentBarbershopDTO;

            private AppointmentBarbersDTO appointmentBarbersDTO;

                private AppointmentClientsDTO appointmentClientsDTO;

                    private AppointmentPaymentsDTO appointmentPaymentsDTO;


    public static AppointmentDTONEW fromEntity(Appointments appointment) {

        BarberService barberService = appointment.getAppointmentDetails().getBarberService();
        Services services = barberService.getServices();
        Barbershops barbershop = barberService.getBarbers().getBarbershop();
        Barbers barber = barberService.getBarbers();
        Clients client = appointment.getAppointmentDetails().getClients();
        Payments payment = appointment.getAppointmentDetails().getPayments();

        return new AppointmentDTONEW(
                appointment.getAppointmentStatus(),
                appointment.getAppointmentType(),
                appointment.getAppointmentDate(),
                appointment.getAppointmentTime(),
                appointment.getAppointmentEndTime(),
                barberService != null ? AppointmentBarberServiceDTO.fromEntity(barberService) : null,
                appointment.getAppointmentTotalPrice(),
                services != null ? AppointmentServiceDTO.fromEntity(services) : null,
                barbershop != null ? AppointmentBarbershopDTO.fromEntity(barbershop) : null,
                barber != null ? AppointmentBarbersDTO.fromEntity(barber) : null,
                client != null ? AppointmentClientsDTO.fromEntity(client) : null,
                payment != null ? AppointmentPaymentsDTO.fromEntity(payment) : null
        );


    }


}
