package com.example.Barbershop.DTO.Appointments;

import com.example.Barbershop.Entity.Appointments.Appointments;
import com.example.Barbershop.Entity.Barbers.BarberService;
import com.example.Barbershop.Entity.Barbers.Barbers;
import com.example.Barbershop.Entity.Barbershops.Barbershops;
import com.example.Barbershop.Entity.Clients.Clients;
import com.example.Barbershop.Entity.Payments.Payments;
import com.example.Barbershop.Entity.Services.Services;
import com.example.Barbershop.Enums.Appointments.AppointmentStatus;
import com.example.Barbershop.Enums.Appointments.AppointmentType;
import com.example.Barbershop.Enums.Barbers.BarberType;
import com.example.Barbershop.Enums.Payments.PaymentType;
import com.example.Barbershop.Enums.Service.ServiceType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
public class AppointmentDTO {

    private AppointmentStatus status;

    private AppointmentType type;

    private LocalDate appointmentDate;

    private LocalDateTime appointmentTime;

    private LocalDateTime appointmentEndTime;

    private BigDecimal totalPrice;

    private Duration serviceDuration;

    private BarberType barberType;

    private String barberName;

    private String barberSurname;

    private ServiceType serviceType;

    private String serviceName;

    private String serviceDescription;

    private String clientName;

    private String clientSurname;

    private String clientPhone;

    private String clientMail;

    private PaymentType paymentType;


    private String barbershopAddress;

    private String barbershopPhone;

    private LocalTime barbershopOpeningTime;

    private LocalTime barbershopClosingTime;


    public static AppointmentDTO fromEntity(Appointments appointment) {

        BarberService barberService = appointment.getAppointmentDetails().getBarberService();
        Barbers barber = appointment.getAppointmentDetails().getBarberService().getBarbers();
        Services services = appointment.getAppointmentDetails().getBarberService().getServices();
        Clients client = appointment.getAppointmentDetails().getClients();
        Payments payment = appointment.getAppointmentDetails().getPayments();
        Barbershops barbershops = barber.getBarbershop();

        return new AppointmentDTO(
                appointment.getAppointmentStatus(),
                appointment.getAppointmentType(),
                appointment.getAppointmentDate(),
                appointment.getAppointmentTime(),
                appointment.getAppointmentEndTime(),
                appointment.getAppointmentTotalPrice(),
                barberService.getServiceDurationTime(),
                barber.getBarberType(),
                barber.getBarberName(),
                barber.getBarberSurname(),
                services.getServiceType(),
                services.getServiceName(),
                services.getServiceDescription(),
                client.getClientName(),
                client.getClientSurname(),
                client.getClientPhone(),
                client.getClientMail(),
                payment.getPaymentType(),
                barbershops.getAddress(),
                barbershops.getPhone(),
                barbershops.getOpeningTime(),
                barbershops.getClosingTime()
        );
    }

}
