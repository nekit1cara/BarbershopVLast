package com.example.Barbershop.DTO.Clients;

import com.example.Barbershop.Entity.Clients.Clients;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;

@Data
@AllArgsConstructor
@Getter
public class AppointmentClientsDTO {

    private String clientName;
    private String clientSurname;
    private String clientPhone;


    public static AppointmentClientsDTO fromEntity(Clients client) {

        return new AppointmentClientsDTO(
                client.getClientName(),
                client.getClientSurname(),
                client.getClientPhone()
        );

    }

}
