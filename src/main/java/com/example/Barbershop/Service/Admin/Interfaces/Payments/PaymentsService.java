package com.example.Barbershop.Service.Admin.Interfaces.Payments;

import com.example.Barbershop.DTO.Payments.PaymentsDTO;
import com.example.Barbershop.Entity.Payments.Payments;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;

import java.time.LocalDateTime;

public interface PaymentsService {

    ResponseEntity<Page<PaymentsDTO>> getAllPayments(int page, int size);

    ResponseEntity<PaymentsDTO> getPaymentById(Long paymentId);

    ResponseEntity<Page<PaymentsDTO>> getPaymentsByDate(int page, int size, LocalDateTime paymentDate);

    ResponseEntity<PaymentsDTO> createPayment(Payments payment);

    ResponseEntity<String> updatePaymentById(Long paymentId, Payments newPaymentInfo);

    ResponseEntity<String> deletePaymentById(Long paymentId);
}
