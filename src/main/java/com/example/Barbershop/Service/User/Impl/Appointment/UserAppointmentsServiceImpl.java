package com.example.Barbershop.Service.User.Impl.Appointment;

import com.example.Barbershop.DTO.Appointments.AppointmentDTONEW;
import com.example.Barbershop.Entity.Appointments.AppointmentDetails;
import com.example.Barbershop.Entity.Appointments.Appointments;
import com.example.Barbershop.Entity.Barbers.BarberService;
import com.example.Barbershop.Entity.Barbers.Barbers;
import com.example.Barbershop.Entity.Clients.Clients;
import com.example.Barbershop.Entity.Payments.Payments;
import com.example.Barbershop.Enums.Appointments.AppointmentStatus;
import com.example.Barbershop.Enums.Appointments.AppointmentType;
import com.example.Barbershop.Enums.Barbers.BarberStatus;
import com.example.Barbershop.Enums.Clients.ClientsStatus;
import com.example.Barbershop.Enums.Service.ServiceType;
import com.example.Barbershop.Exceptions.Exceptions.CustomAlreadyExistException;
import com.example.Barbershop.Exceptions.Exceptions.CustomAppointmentException;
import com.example.Barbershop.Exceptions.Exceptions.CustomConflictException;
import com.example.Barbershop.Exceptions.Exceptions.CustomNotFoundException;
import com.example.Barbershop.Repository.Appointments.AppointmentDetailsRepository;
import com.example.Barbershop.Repository.Appointments.AppointmentsRepository;
import com.example.Barbershop.Repository.Barbers.BarberServiceRepository;
import com.example.Barbershop.Repository.Clients.ClientsRepository;
import com.example.Barbershop.Repository.Payments.PaymentsRepository;
import com.example.Barbershop.Service.User.Interfaces.Appointments.UserAppointmentService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Optional;

@Service
public class UserAppointmentsServiceImpl implements UserAppointmentService {

    private final AppointmentsRepository appointmentsRepository;

    private final AppointmentDetailsRepository appointmentDetailsRepository;

    private final PaymentsRepository paymentsRepository;

    private final BarberServiceRepository barberServiceRepository;

    private final ClientsRepository clientsRepository;

    @Autowired
    public UserAppointmentsServiceImpl(AppointmentsRepository appointmentsRepository,
                                       AppointmentDetailsRepository appointmentDetailsRepository,
                                       PaymentsRepository paymentsRepository,
                                       BarberServiceRepository barberServiceRepository,
                                       ClientsRepository clientsRepository) {
        this.appointmentDetailsRepository = appointmentDetailsRepository;
        this.appointmentsRepository = appointmentsRepository;
        this.paymentsRepository = paymentsRepository;
        this.barberServiceRepository = barberServiceRepository;
        this.clientsRepository = clientsRepository;
    }


    @Override
    public ResponseEntity<Page<AppointmentDTONEW>> getAllAppointments(HttpSession session, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        String sessionId = getSessionId(session);
        Page<Appointments> appointments = appointmentsRepository.findAllBySessionId(sessionId, pageable);

        Page<AppointmentDTONEW> appointmentDTO = appointments.map(AppointmentDTONEW::fromEntity);

        return ResponseEntity.status(HttpStatus.OK).body(appointmentDTO);
    }

    @Override
    public ResponseEntity<AppointmentDTONEW> getAppointmentById(HttpSession session, Long id) {

        String sessionId = getSessionId(session);

        Optional<Appointments> appointment = Optional.ofNullable(appointmentsRepository.findBySessionIdAndId(sessionId, id)
                .orElseThrow(() -> new CustomNotFoundException("Запись : " + id + " не найдена.")));

        if (appointment.isEmpty()) {
            throw new CustomNotFoundException("Запись : " + id + " пустая.");
        }

        Appointments foundedAppointment = appointment.get();
        AppointmentDTONEW appointmentDTONEW = AppointmentDTONEW.fromEntity(foundedAppointment);

        return ResponseEntity.status(HttpStatus.OK).body(appointmentDTONEW);
    }

    @Override
    public ResponseEntity<Page<AppointmentDTONEW>> getAppointmentsByDate(HttpSession session, int page, int size, LocalDate date) {

        String sessionId = getSessionId(session);
        Pageable pageable = PageRequest.of(page, size);
        Page<Appointments> appointmentsByDate = appointmentsRepository.findBySessionIdAndAppointmentDate(sessionId, date, pageable);

        if (appointmentsByDate.isEmpty()) {
            throw new CustomNotFoundException("Записи на дату : " + date + " не найдены.");
        }
        Page<AppointmentDTONEW> appointmentDTO = appointmentsByDate.map(AppointmentDTONEW::fromEntity);

        return ResponseEntity.status(HttpStatus.OK).body(appointmentDTO);
    }

    @Override
    public ResponseEntity<Page<AppointmentDTONEW>> getAppointmentsByStatus(HttpSession session, int page, int size, AppointmentStatus status) {

        String sessionId = getSessionId(session);
        Pageable pageable = PageRequest.of(page, size);
        Page<Appointments> appointmentsByDate = appointmentsRepository.findBySessionIdAndAppointmentStatus(sessionId, status, pageable);

        if (appointmentsByDate.isEmpty()) {
            throw new CustomNotFoundException("Записи по статусу : " + status + " не найдены.");
        }

        Page<AppointmentDTONEW> appointmentDTO = appointmentsByDate.map(AppointmentDTONEW::fromEntity);
        return ResponseEntity.status(HttpStatus.OK).body(appointmentDTO);
    }

    @Override
    @Transactional
    public ResponseEntity<AppointmentDTONEW> createAppointment(HttpSession session, Appointments appointment) {

        String sessionId = getSessionId(session);
        appointment.setSessionId(sessionId);
        appointment.setAppointmentStatus(AppointmentStatus.OPEN);
        AppointmentDetails appointmentDetails = appointment.getAppointmentDetails();


        BarberService barberService = appointment.getAppointmentDetails().getBarberService();
        Long barberServiceId = barberService.getId();
        barberService = barberServiceRepository.findById(barberServiceId)
                .orElseThrow(() -> new CustomNotFoundException("Барбер не найден"));


        Barbers barber = barberService.getBarbers();

        if (!barber.getBarberStatus().equals(BarberStatus.AVAILABLE)) {

            throw new CustomNotFoundException("На данный момент , барбер : " + barber.getBarberName() + " " +
                    barber.getBarberSurname() + " не доступен.");
        }

        if (appointment.getAppointmentTime() == null) {
            throw new CustomConflictException("Дата на запись не указана.");
        }

        if (appointment.getAppointmentDate().isBefore(LocalDate.now())) {
            throw new CustomConflictException("День записи не может быть раньше текущего дня.");
        }
        appointment.setAppointmentDate(appointment.getAppointmentTime().toLocalDate());


        barberService.getBarbers().setBarberStatus(BarberStatus.BUSY);


        Clients client = appointmentDetails.getClients();

        if (clientsRepository.existsByClientNameAndClientSurnameAndClientMail(client.getClientName(),
                client.getClientSurname(),
                client.getClientMail())) {

            Optional<Clients> existingClient = clientsRepository.findByClientNameAndClientSurnameAndClientMail(client.getClientName(),
                    client.getClientSurname(),
                    client.getClientMail());
            if (existingClient.isEmpty()) {
                throw new CustomNotFoundException("Данные клиента не указаны.");
            }

            Clients foundedClient = existingClient.get();
            foundedClient.setClientVisitation(foundedClient.getClientVisitation() + 1);
            appointment.getAppointmentDetails().setClients(foundedClient);
        } else {
            Clients newClient = createNewClient(appointmentDetails);
            appointmentDetails.setClients(newClient);
        }

        Payments payment = createNewPayment(appointmentDetails, barberService);
        appointmentDetails.setPayments(payment);

        appointment.setAppointmentTime(appointment.getAppointmentTime());

        if (appointmentsRepository.existsByAppointmentTimeAndAppointmentDetails_BarberService_Barbers_BarberSurname(appointment.getAppointmentTime(),
                barber.getBarberSurname())) {
            throw new CustomAlreadyExistException("На данное время : " + appointment.getAppointmentTime() + " " +
                    "Барбер : " + barber.getBarberSurname() + " " + barber.getBarberName() + " занят.");
        }

        if (appointment.getAppointmentTime().isBefore(LocalDateTime.now())) {
            throw new CustomConflictException("Дата бронирования не может быть раньше текущего времени");
        }


        appointment.setAppointmentEndTime(appointment.getAppointmentTime().plus(barberService.getServiceDurationTime()));

        if (appointment.getAppointmentEndTime().isBefore(appointment.getAppointmentTime()) ||
                appointment.getAppointmentTime().isAfter(appointment.getAppointmentEndTime())) {
            throw new CustomConflictException("Дата начала записи не может быть после даты окончания записи");
        }


        if (appointmentsRepository.existsByAppointmentDetails_BarberServiceAndAppointmentTimeLessThanAndAppointmentEndTimeGreaterThan(barberService,
                appointment.getAppointmentEndTime(),
                appointment.getAppointmentTime())) {
            throw new CustomConflictException("На данный период ," + appointment.getAppointmentTime() + " барбер : " +
                    barberService.getBarbers().getBarberName() + " " +
                    barberService.getBarbers().getBarberSurname() + " уже занят ");
        }

        LocalDateTime endWorkTime = LocalDateTime.of(appointment.getAppointmentTime().toLocalDate(),
                LocalTime.of(19, 0));

        if (appointment.getAppointmentTime().isAfter(endWorkTime)) {
            throw new CustomConflictException("На данный момент барбершоп закрыт");
        }


        appointment.setAppointmentTotalPrice(barberService.getServicePrice());
        appointmentDetails.setBarberService(barberService);
        appointmentDetailsRepository.save(appointmentDetails);
        appointment.setAppointmentDetails(appointmentDetails);

        ServiceType serviceType = barberService.getServices().getServiceType();

        switch (serviceType) {

            case HAIRCUT_MODERN:
                appointment.setAppointmentType(AppointmentType.HAIRCUT_MODERN);
                break;
            case HAIRCUT_CLASSIC:
                appointment.setAppointmentType(AppointmentType.HAIRCUT_CLASSIC);
                break;
            case KING_BEAR_CUR:
                appointment.setAppointmentType(AppointmentType.KING_BEAR_CUR);
                break;
            case BEAR_CUT:
                appointment.setAppointmentType(AppointmentType.BEAR_CUT);
                break;
            case STYLING:
                appointment.setAppointmentType(AppointmentType.STYLING);
                break;
            case COMPLEX:
                appointment.setAppointmentType(AppointmentType.COMPLEX);
                break;
            default:
                throw new CustomAppointmentException("Услуга не найдена.");
        }

        appointmentsRepository.save(appointment);

        AppointmentDTONEW appointmentDTO = AppointmentDTONEW.fromEntity(appointment);

        return ResponseEntity.status(HttpStatus.CREATED).body(appointmentDTO);
    }


    /// ///////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

    private Clients createNewClient(AppointmentDetails appointmentDetails) {
        Clients newClient = new Clients();
        newClient.setClientStatus(ClientsStatus.NEW);
        newClient.setClientName(appointmentDetails.getClients().getClientName());
        newClient.setClientSurname(appointmentDetails.getClients().getClientSurname());
        newClient.setClientPhone(appointmentDetails.getClients().getClientPhone());
        newClient.setClientMail(appointmentDetails.getClients().getClientMail());
        newClient.setClientVisitation(1);
        clientsRepository.save(newClient);
        return newClient;
    }

    private Payments createNewPayment(AppointmentDetails appointmentDetails, BarberService barberService) {
        Payments payment = new Payments();
        payment.setPaymentType(appointmentDetails.getPayments().getPaymentType());
        payment.setPaymentAmount(barberService.getServicePrice());
        payment.setPaymentDate(LocalDateTime.now());
        paymentsRepository.save(payment);
        return payment;
    }

    private String getSessionId(HttpSession session) {
        try {
            return session.getId();
        } catch (CustomNotFoundException e) {
            throw new CustomNotFoundException("Ошибка инициализации сессии  " + e.getMessage());
        }
    }
}
