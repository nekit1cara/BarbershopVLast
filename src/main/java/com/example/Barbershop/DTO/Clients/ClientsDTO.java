package com.example.Barbershop.DTO.Clients;

import com.example.Barbershop.Entity.Clients.Clients;
import com.example.Barbershop.Enums.Clients.ClientsStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
public class ClientsDTO {

    private ClientsStatus clientStatus;
    private String clientName;
    private String clientSurname;
    private String clientPhone;
    private String clientMail;
    private Integer clientVisitation;


    public static ClientsDTO fromEntity(Clients client) {

        return new ClientsDTO(
                client.getClientStatus(),
                client.getClientName(),
                client.getClientSurname(),
                client.getClientPhone(),
                client.getClientMail(),
                client.getClientVisitation()
        );

    }

}
