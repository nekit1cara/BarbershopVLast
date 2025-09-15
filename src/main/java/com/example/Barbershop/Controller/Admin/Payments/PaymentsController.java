package com.example.Barbershop.Controller.Admin.Payments;

import com.example.Barbershop.DTO.Payments.GetPaymentByDateDTO;
import com.example.Barbershop.DTO.Payments.PaymentsDTO;
import com.example.Barbershop.Entity.Payments.Payments;
import com.example.Barbershop.Service.Admin.Interfaces.Payments.PaymentsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ru/admin/payments")
public class PaymentsController {

    private final PaymentsService paymentsService;

    @Autowired
    public PaymentsController(PaymentsService paymentsService) {
        this.paymentsService = paymentsService;
    }

    @GetMapping
    @PreAuthorize("hasAnyAuthority('ADMIN' , 'MODERATOR' , 'CHIEF_ADMIN')")
    public ResponseEntity<Page<PaymentsDTO>> getAllPayments(@RequestParam(defaultValue = "0") int page,
                                                            @RequestParam(defaultValue = "10") int size) {
        return paymentsService.getAllPayments(page, size);
    }

    @GetMapping("/{paymentId}")
    @PreAuthorize("hasAnyAuthority('ADMIN' , 'MODERATOR' , 'CHIEF_ADMIN')")
    public ResponseEntity<PaymentsDTO> getPaymentById(@PathVariable Long paymentId) {
        return paymentsService.getPaymentById(paymentId);
    }

    @GetMapping("/date")
    @PreAuthorize("hasAnyAuthority('ADMIN' , 'MODERATOR' , 'CHIEF_ADMIN')")
    public ResponseEntity<Page<PaymentsDTO>> getPaymentByDate(@RequestParam(defaultValue = "0") int page,
                                                                @RequestParam(defaultValue = "10") int size,
                                                                @RequestBody GetPaymentByDateDTO date) {
        return paymentsService.getPaymentsByDate(page, size, date.getPaymentDate());
    }

    @PostMapping("/create")
    @PreAuthorize("hasAnyAuthority('ADMIN' , 'CHIEF_ADMIN')")
    public ResponseEntity<PaymentsDTO> createPayment(@RequestBody Payments payment) {
        return paymentsService.createPayment(payment);
    }

    @PutMapping("/update/{paymentId}")
    @PreAuthorize("hasAnyAuthority('ADMIN' , 'CHIEF_ADMIN')")
    public ResponseEntity<String> updatePaymentById(@PathVariable Long paymentId,
                                                    @RequestBody Payments newPaymentInfo) {
        return paymentsService.updatePaymentById(paymentId, newPaymentInfo);
    }

    @DeleteMapping("/delete/{paymentId}")
    @PreAuthorize("hasAnyAuthority('ADMIN' , 'CHIEF_ADMIN')")
    public ResponseEntity<String> deletePaymentById(@PathVariable Long paymentId) {
        return paymentsService.deletePaymentById(paymentId);
    }

}
