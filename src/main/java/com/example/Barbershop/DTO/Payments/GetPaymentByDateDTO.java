package com.example.Barbershop.DTO.Payments;

import com.example.Barbershop.Entity.Payments.Payments;
import com.example.Barbershop.Enums.Payments.PaymentType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
public class GetPaymentByDateDTO {


    private PaymentType paymentType;

    private BigDecimal paymentAmount;

    private LocalDateTime paymentDate;



    public static GetPaymentByDateDTO fromEntity(Payments payments) {

        return new GetPaymentByDateDTO(
                payments.getPaymentType(),
                payments.getPaymentAmount(),
                payments.getPaymentDate()
        );

    }

}
