package com.example.Barbershop.Service.Admin.Interfaces.Clients;

import com.example.Barbershop.DTO.Clients.ClientsDTO;
import com.example.Barbershop.Entity.Clients.Clients;
import com.example.Barbershop.Enums.Clients.ClientsStatus;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;

public interface ClientsService {

    ResponseEntity<Page<ClientsDTO>> getAllClients(int page, int size);

    ResponseEntity<ClientsDTO> getClientById(Long clientId);

    ResponseEntity<ClientsDTO> getClientByNameAndSurname(String name, String surname);

    ResponseEntity<Page<ClientsDTO>> getClientByStatus(int page, int size,ClientsStatus status);

    ResponseEntity<ClientsDTO> createClient(Clients client);

    ResponseEntity<String> updateClientById(Long clientId, Clients newClientInfo);

    ResponseEntity<String> deleteClientById(Long clientId);

}
