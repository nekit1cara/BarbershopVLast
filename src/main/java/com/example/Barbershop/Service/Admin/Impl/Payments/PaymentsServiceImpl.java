package com.example.Barbershop.Service.Admin.Impl.Payments;

import com.example.Barbershop.DTO.Payments.PaymentsDTO;
import com.example.Barbershop.Entity.Payments.Payments;
import com.example.Barbershop.Enums.Payments.PaymentType;
import com.example.Barbershop.Exceptions.Exceptions.CustomConflictException;
import com.example.Barbershop.Exceptions.Exceptions.CustomNotFoundException;
import com.example.Barbershop.Repository.Payments.PaymentsRepository;
import com.example.Barbershop.Service.Admin.Interfaces.Payments.PaymentsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class PaymentsServiceImpl implements PaymentsService {

    private final PaymentsRepository paymentsRepository;


    @Autowired
    public PaymentsServiceImpl(PaymentsRepository paymentsRepository) {
        this.paymentsRepository = paymentsRepository;
    }


    @Override
    public ResponseEntity<Page<PaymentsDTO>> getAllPayments(int page, int size) {

        Pageable pageable = PageRequest.of(page, size);
        Page<Payments> payments = paymentsRepository.findAll(pageable);
        Page<PaymentsDTO> paymentsDTO = payments.map(PaymentsDTO::fromEntity);

        return ResponseEntity.status(HttpStatus.OK).body(paymentsDTO);

    }

    @Override
    public ResponseEntity<PaymentsDTO> getPaymentById(Long paymentId) {

        Optional<Payments> paymentToFind = Optional.ofNullable(paymentsRepository.findById(paymentId)
                .orElseThrow(() -> new CustomNotFoundException("Оплата   : " + paymentId + " не  найдена.")));

        if (paymentToFind.isEmpty()) {
            throw new CustomNotFoundException("  Оплата : " + paymentId + " пустая.");
        }

        Payments foundedPayment = paymentToFind.get();
        PaymentsDTO paymentsDTO = PaymentsDTO.fromEntity(foundedPayment);

        return ResponseEntity.status(HttpStatus.OK).body(paymentsDTO);

    }

    @Override
    public ResponseEntity<Page<PaymentsDTO>> getPaymentsByDate(int page, int size, LocalDateTime paymentDate) {

        Pageable pageable = PageRequest.of(page, size);
        Page<Payments> payments = paymentsRepository.findByPaymentDate(paymentDate, pageable);

        if (payments.isEmpty()) {
            throw new CustomNotFoundException("Оплаты по дате : " + paymentDate + " не найдены.");
        }

        Page<PaymentsDTO> paymentsDTO = payments.map(PaymentsDTO::fromEntity);
        return ResponseEntity.status(HttpStatus.OK).body(paymentsDTO);
    }

    @Override
    public ResponseEntity<PaymentsDTO> createPayment(Payments payment) {

        payment.setPaymentDate(LocalDateTime.now());

        if (payment.getPaymentAmount().compareTo(BigDecimal.ZERO) <= 0) {
            throw new CustomConflictException("Сумма оплаты не может быть меньше или равно =");
        }

        if (payment.getPaymentType().equals(PaymentType.CARD)) {
            payment.setPaymentDate(LocalDateTime.now());
        }

        paymentsRepository.save(payment);

        PaymentsDTO paymentsDTO = PaymentsDTO.fromEntity(payment);
        return ResponseEntity.status(HttpStatus.CREATED).body(paymentsDTO);
    }

    @Override
    public ResponseEntity<String> updatePaymentById(Long paymentId, Payments newPaymentInfo) {

        Optional<Payments> payments = Optional.ofNullable(paymentsRepository.findById(paymentId)
                .orElseThrow(() -> new CustomNotFoundException("Оплата  :  " + paymentId + " не найдена.")));

        if (payments.isEmpty()) {
            throw new CustomNotFoundException("Оплата : " + paymentId + " пустая.");
        }

        Payments foundedPayment = payments.get();

        if (newPaymentInfo.getPaymentType() != null) {
            foundedPayment.setPaymentType(newPaymentInfo.getPaymentType());
        }
        if (newPaymentInfo.getPaymentDate() != null) {
            foundedPayment.setPaymentDate(newPaymentInfo.getPaymentDate());
        }
        if (newPaymentInfo.getPaymentAmount() != null) {
            foundedPayment.setPaymentAmount(newPaymentInfo.getPaymentAmount());
        }

        paymentsRepository.save(foundedPayment);
        return ResponseEntity.status(HttpStatus.OK).body("Оплата " + paymentId + " успешно обновленна");

    }

    @Override
    public ResponseEntity<String> deletePaymentById(Long paymentId) {

        Optional<Payments> payments = Optional.ofNullable(paymentsRepository.findById(paymentId)
                .orElseThrow(() -> new CustomNotFoundException("Оплата : " + paymentId + " не найдена.")));

        if (payments.isEmpty()) {
            throw new CustomNotFoundException("Оплата : " + paymentId + " пустая.");
        }

        Payments foundedPayment = payments.get();
        paymentsRepository.delete(foundedPayment);
        return ResponseEntity.status(HttpStatus.OK).body("Оплата : " + paymentId + " успешно удалена.");

    }
}
