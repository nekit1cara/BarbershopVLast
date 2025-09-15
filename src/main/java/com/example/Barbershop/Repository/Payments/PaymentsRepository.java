package com.example.Barbershop.Repository.Payments;

import com.example.Barbershop.Entity.Payments.Payments;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;

public interface PaymentsRepository extends JpaRepository<Payments, Long> {

    Page<Payments> findByPaymentDate(LocalDateTime dateTime, Pageable pageable);

}
