package com.example.Barbershop.Service.Admin.Impl.Appointment;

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
import com.example.Barbershop.Repository.Barbers.BarbersRepository;
import com.example.Barbershop.Repository.Clients.ClientsRepository;
import com.example.Barbershop.Repository.Payments.PaymentsRepository;
import com.example.Barbershop.Service.Admin.Interfaces.Appointments.AppointmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Optional;

@Service
public class AppointmentsServiceImpl implements AppointmentService {

    private final AppointmentsRepository appointmentsRepository;

    private final AppointmentDetailsRepository appointmentDetailsRepository;

    private final PaymentsRepository paymentsRepository;

    private final BarberServiceRepository barberServiceRepository;

    private final ClientsRepository clientsRepository;

    private final BarbersRepository barbersRepository;

    @Autowired
    public AppointmentsServiceImpl(AppointmentsRepository appointmentsRepository,
                                   AppointmentDetailsRepository appointmentDetailsRepository,
                                   PaymentsRepository paymentsRepository,
                                   BarberServiceRepository barberServiceRepository,
                                   ClientsRepository clientsRepository,
                                   BarbersRepository barbersRepository) {
        this.appointmentDetailsRepository = appointmentDetailsRepository;
        this.appointmentsRepository = appointmentsRepository;
        this.paymentsRepository = paymentsRepository;
        this.barberServiceRepository = barberServiceRepository;
        this.clientsRepository = clientsRepository;
        this.barbersRepository = barbersRepository;
    }


    @Override
    public ResponseEntity<Page<AppointmentDTONEW>> getAllAppointments(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Appointments> appointments = appointmentsRepository.findAll(pageable);

        Page<AppointmentDTONEW> appointmentDTO = appointments.map(AppointmentDTONEW::fromEntity);

        return ResponseEntity.status(HttpStatus.OK).body(appointmentDTO);
    }

    @Override
    public ResponseEntity<AppointmentDTONEW> getAppointmentById(Long id) {

        Optional<Appointments> appointment = Optional.ofNullable(appointmentsRepository.findById(id)
                .orElseThrow(() -> new CustomNotFoundException("Запись : " + id + " не найдена.")));

        if (appointment.isEmpty()) {
            throw new CustomNotFoundException("Запись : " + id + " пустая.");
        }

        Appointments foundedAppointment = appointment.get();
        AppointmentDTONEW appointmentDTO = AppointmentDTONEW.fromEntity(foundedAppointment);

        return ResponseEntity.status(HttpStatus.OK).body(appointmentDTO);
    }

    @Override
    public ResponseEntity<Page<AppointmentDTONEW>> getAppointmentsByDate(int page, int size, LocalDate date) {

        Pageable pageable = PageRequest.of(page, size);
        Page<Appointments> appointmentsByDate = appointmentsRepository.findByAppointmentDate(date, pageable);

        if (appointmentsByDate.isEmpty()) {
            throw new CustomNotFoundException("Записи на дату : " + date + " не найдены.");
        }
        Page<AppointmentDTONEW> appointmentDTO = appointmentsByDate.map(AppointmentDTONEW::fromEntity);

        return ResponseEntity.status(HttpStatus.OK).body(appointmentDTO);
    }

    @Override
    public ResponseEntity<Page<AppointmentDTONEW>> getAppointmentsByStatus(int page, int size, AppointmentStatus status) {

        Pageable pageable = PageRequest.of(page, size);
        Page<Appointments> appointmentsByDate = appointmentsRepository.findByAppointmentStatus(status, pageable);

        if (appointmentsByDate.isEmpty()) {
            throw new CustomNotFoundException("Записи по статусу : " + status + " не найдены.");
        }

        Page<AppointmentDTONEW> appointmentDTO = appointmentsByDate.map(AppointmentDTONEW::fromEntity);
        return ResponseEntity.status(HttpStatus.OK).body(appointmentDTO);
    }

    @Override
    @Transactional
    public ResponseEntity<AppointmentDTONEW> createAppointment(Appointments appointment) {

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


    @Override
    @Transactional
    public ResponseEntity<AppointmentDTONEW> updateAppointmentById(Long id, @Validated Appointments newAppointmentInfo) {

        Optional<Appointments> appointment = Optional.ofNullable(appointmentsRepository.findById(id)
                .orElseThrow(() -> new CustomNotFoundException("Запись : " + id + " не найдена.")));

        if (appointment.isEmpty()) {
            throw new CustomNotFoundException("Запись : " + id + " пустая.");
        }


        AppointmentDetails newAppointmentDetails = newAppointmentInfo.getAppointmentDetails();
        Clients newAppointmentClientInfo = newAppointmentDetails.getClients();
        Payments newAppointmentPaymentInfo = newAppointmentDetails.getPayments();

        Appointments currentAppointment = appointment.get();
        AppointmentDetails currentAppointmentDetails = currentAppointment.getAppointmentDetails();
        Clients currentClientInfo = currentAppointmentDetails.getClients();
        Payments currentAppointmentPaymentInfo = currentAppointmentDetails.getPayments();

        if (newAppointmentInfo.getAppointmentStatus() != null) {
            currentAppointment.setAppointmentStatus(newAppointmentInfo.getAppointmentStatus());
        }
        if (newAppointmentInfo.getAppointmentTime() != null) {
            currentAppointment.setAppointmentTime(newAppointmentInfo.getAppointmentTime());
        }
        if (newAppointmentInfo.getAppointmentType() != null) {
            currentAppointment.setAppointmentType(newAppointmentInfo.getAppointmentType());
        }
        if (newAppointmentInfo.getAppointmentTotalPrice() != null) {
            currentAppointment.setAppointmentTotalPrice(newAppointmentInfo.getAppointmentTotalPrice());
        }
        if (newAppointmentDetails.getBarberService() != null) {
            currentAppointmentDetails.setBarberService(newAppointmentDetails.getBarberService());
            barberServiceRepository.save(newAppointmentDetails.getBarberService());
        }
        if (newAppointmentDetails.getBarberService().getBarbers() != null) {
            currentAppointmentDetails.getBarberService().setBarbers(newAppointmentDetails.getBarberService().getBarbers());
            appointmentDetailsRepository.save(currentAppointmentDetails);
        }
        if (newAppointmentDetails.getPayments() != null) {
            currentAppointmentDetails.setPayments(newAppointmentDetails.getPayments());
            appointmentDetailsRepository.save(currentAppointmentDetails);
        }
        if (newAppointmentDetails.getClients() != null) {
            currentAppointmentDetails.setClients(newAppointmentDetails.getClients());

            if (newAppointmentClientInfo.getClientStatus() != null) {
                currentClientInfo.setClientStatus(newAppointmentClientInfo.getClientStatus());
            }
            if (newAppointmentClientInfo.getClientName() != null) {
                currentClientInfo.setClientName(newAppointmentClientInfo.getClientName());
            }
            if (newAppointmentClientInfo.getClientSurname() != null) {
                currentClientInfo.setClientSurname(newAppointmentClientInfo.getClientSurname());
            }
            if (newAppointmentClientInfo.getClientPhone() != null) {
                currentClientInfo.setClientPhone(newAppointmentClientInfo.getClientPhone());
            }
            if (newAppointmentClientInfo.getClientMail() != null) {
                currentClientInfo.setClientMail(newAppointmentClientInfo.getClientMail());
            }
            if (newAppointmentClientInfo.getClientVisitation() != null) {
                currentClientInfo.setClientVisitation(newAppointmentClientInfo.getClientVisitation());
            }

            clientsRepository.save(currentClientInfo);
        }
        if (newAppointmentDetails.getPayments() != null) {
            currentAppointmentDetails.setPayments(newAppointmentDetails.getPayments());

            if (newAppointmentPaymentInfo.getPaymentDate() != null) {
                currentAppointmentPaymentInfo.setPaymentDate(newAppointmentPaymentInfo.getPaymentDate());
            }
            if (newAppointmentPaymentInfo.getAppointmentDetails() != null) {
                currentAppointmentPaymentInfo.setAppointmentDetails(newAppointmentPaymentInfo.getAppointmentDetails());
            }
            if (newAppointmentPaymentInfo.getPaymentAmount() != null) {
                currentAppointmentPaymentInfo.setPaymentAmount(newAppointmentPaymentInfo.getPaymentAmount());
            }

            paymentsRepository.save(currentAppointmentPaymentInfo);
        }

        appointmentDetailsRepository.save(currentAppointmentDetails);
        appointmentsRepository.save(currentAppointment);

        AppointmentDTONEW currentAppointmentDTO = AppointmentDTONEW.fromEntity(currentAppointment);
        return ResponseEntity.status(HttpStatus.OK).body(currentAppointmentDTO);
    }

    @Override
    @Transactional
    public ResponseEntity<AppointmentDTONEW> updateAppointmentStatusById(Long id, AppointmentStatus status) {

        Optional<Appointments> appointment = Optional.ofNullable(appointmentsRepository.findById(id)
                .orElseThrow(() -> new CustomNotFoundException("Запись : " + id + " не найдена.")));

        if (appointment.isEmpty()) {
            throw new CustomNotFoundException("Запись : " + id + " пустая.");
        }

        Appointments foundedAppointment = appointment.get();
        foundedAppointment.setAppointmentStatus(status);
        appointmentsRepository.save(foundedAppointment);

        if (status.equals(AppointmentStatus.CLOSE)) {
            Barbers currentBarber = foundedAppointment.getAppointmentDetails().getBarberService().getBarbers();
            currentBarber.setBarberStatus(BarberStatus.AVAILABLE);
            barbersRepository.save(currentBarber);
        }

        AppointmentDTONEW appointmentDTO = AppointmentDTONEW.fromEntity(foundedAppointment);

        return ResponseEntity.status(HttpStatus.OK).body(appointmentDTO);

    }

    @Override
    @Transactional
    public ResponseEntity<String> deleteAppointmentById(Long id) {

        Optional<Appointments> appointment = Optional.ofNullable(appointmentsRepository.findById(id)
                .orElseThrow(() -> new CustomNotFoundException("Запись : " + id + " не найдена.")));

        if (appointment.isEmpty()) {
            throw new CustomNotFoundException("Запись : " + id + " пустая.");
        }

        Appointments foundedAppointment = appointment.get();

        if (foundedAppointment.getAppointmentStatus().equals(AppointmentStatus.IN_PROGRESS)) {
            throw new CustomAppointmentException("На данный момент сеанс еще длиться");
        }

        AppointmentDetails appointmentDetails = foundedAppointment.getAppointmentDetails();
        Long appointmentDetailId = appointmentDetails.getId();

        Barbers barber = appointmentDetails.getBarberService().getBarbers();

        barber.setBarberStatus(BarberStatus.AVAILABLE);
        barbersRepository.save(barber);

        Payments payment = appointmentDetails.getPayments();
        appointmentDetails.setBarberService(null);
        appointmentDetails.setClients(null);
        appointmentDetails.setPayments(null);
        paymentsRepository.delete(payment);
        foundedAppointment.setAppointmentDetails(null);
        appointmentDetailsRepository.deleteById(appointmentDetailId);
        appointmentsRepository.delete(foundedAppointment);

        return ResponseEntity.status(HttpStatus.OK).body("Запись " + id + " успешно отменена.");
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
}
