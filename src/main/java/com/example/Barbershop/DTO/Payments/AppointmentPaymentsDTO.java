package com.example.Barbershop.DTO.Payments;

import com.example.Barbershop.Entity.Payments.Payments;
import com.example.Barbershop.Enums.Payments.PaymentType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;

@Data
@AllArgsConstructor
@Getter
public class AppointmentPaymentsDTO {

    private PaymentType paymentType;


    public static AppointmentPaymentsDTO fromEntity(Payments payment) {

        return new AppointmentPaymentsDTO(
                payment.getPaymentType()
        );

    }

}
