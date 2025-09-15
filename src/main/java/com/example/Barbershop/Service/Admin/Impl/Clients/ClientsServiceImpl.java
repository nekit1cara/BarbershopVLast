package com.example.Barbershop.Service.Admin.Impl.Clients;

import com.example.Barbershop.DTO.Clients.ClientsDTO;
import com.example.Barbershop.Entity.Clients.Clients;
import com.example.Barbershop.Enums.Clients.ClientsStatus;
import com.example.Barbershop.Exceptions.Exceptions.CustomAlreadyExistException;
import com.example.Barbershop.Exceptions.Exceptions.CustomNotFoundException;
import com.example.Barbershop.Repository.Clients.ClientsRepository;
import com.example.Barbershop.Service.Admin.Interfaces.Clients.ClientsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ClientsServiceImpl implements ClientsService {

    private final ClientsRepository clientsRepository;


    @Autowired
    public ClientsServiceImpl(ClientsRepository clientsRepository) {
        this.clientsRepository = clientsRepository;
    }

    @Override
    public ResponseEntity<Page<ClientsDTO>> getAllClients(int page, int size) {

        Pageable pageable = PageRequest.of(page, size);
        Page<Clients> clients = clientsRepository.findAll(pageable);

        Page<ClientsDTO> clientsDTO = clients.map(ClientsDTO::fromEntity);

        return ResponseEntity.status(HttpStatus.OK).body(clientsDTO);

    }

    @Override
    public ResponseEntity<ClientsDTO> getClientById(Long clientId) {

        Optional<Clients> clients = Optional.ofNullable(clientsRepository.findById(clientId)
                .orElseThrow(() -> new CustomNotFoundException("Клиент : " + clientId + " не найден.")));

            if (clients.isEmpty()) {
                throw new CustomNotFoundException("Данные Клиента : " + clientId + " пустые.");
            }

        Clients foundedClient = clients.get();

        ClientsDTO clientsDTO = ClientsDTO.fromEntity(foundedClient);

        return ResponseEntity.status(HttpStatus.OK).body(clientsDTO);
    }

    @Override
    public ResponseEntity<ClientsDTO> getClientByNameAndSurname(String name, String surname) {

        Optional<Clients> clients = Optional.ofNullable(clientsRepository.findByClientNameAndClientSurname(name,surname)
                .orElseThrow(() -> new CustomNotFoundException("Клиент : " + name + " " + surname + " не найден.")));

        if (clients.isEmpty()) {
            throw new CustomNotFoundException("Данные Клиента : " + name + " " + surname + " пустые.");
        }

        Clients foundedClient = clients.get();

        ClientsDTO clientsDTO = ClientsDTO.fromEntity(foundedClient);

        return ResponseEntity.status(HttpStatus.OK).body(clientsDTO);
    }

    @Override
    public ResponseEntity<Page<ClientsDTO>> getClientByStatus(int page, int size,ClientsStatus status) {

        Pageable pageable = PageRequest.of(page,size);
        Page<Clients> clients = clientsRepository.findByClientStatus(status,pageable);

        Page<ClientsDTO> clientsDTO = clients.map(ClientsDTO::fromEntity);

        return ResponseEntity.status(HttpStatus.OK).body(clientsDTO);
    }

    @Override
    public ResponseEntity<ClientsDTO> createClient(Clients client) {

        if (clientsRepository.existsByClientNameAndClientSurnameAndClientMail(client.getClientName(),client.getClientSurname(),client.getClientMail())) {
            throw new CustomAlreadyExistException("Клиент с почтой: " + client.getClientMail() + " уже существует");
        }

        client.setClientStatus(ClientsStatus.NEW);
        clientsRepository.save(client);

        ClientsDTO clientsDTO = ClientsDTO.fromEntity(client);

        return ResponseEntity.status(HttpStatus.CREATED).body(clientsDTO);
    }

    @Override
    public ResponseEntity<String> updateClientById(Long clientId, Clients newClientInfo) {

        Optional<Clients> clientToFind = Optional.ofNullable(clientsRepository.findById(clientId)
                .orElseThrow(() -> new CustomNotFoundException("Клиент : " + clientId + " не найден.")));

            if (clientToFind.isEmpty()) {
                throw new CustomNotFoundException("Данные Клиента : " + clientId + " пустые.");
            }

        Clients foundedClient = clientToFind.get();

            if (newClientInfo.getClientStatus() != null) {
                foundedClient.setClientStatus(newClientInfo.getClientStatus());
            }
            if (newClientInfo.getClientName() != null) {
                foundedClient.setClientName(newClientInfo.getClientName());
            }
            if (newClientInfo.getClientSurname() != null) {
                foundedClient.setClientSurname(newClientInfo.getClientSurname());
            }
            if (newClientInfo.getClientPhone() != null) {
                foundedClient.setClientPhone(newClientInfo.getClientPhone());
            }
            if (newClientInfo.getClientMail() != null) {
                foundedClient.setClientMail(newClientInfo.getClientMail());
            }
            if (newClientInfo.getClientVisitation() != null) {
                foundedClient.setClientVisitation(newClientInfo.getClientVisitation());
            }

        clientsRepository.save(foundedClient);
            return ResponseEntity.status(HttpStatus.OK).body("Данные клиента : " + clientId + " успешно обновлены.");
    }

    @Override
    public ResponseEntity<String> deleteClientById(Long clientId) {

        Optional<Clients> clientToFind = Optional.ofNullable(clientsRepository.findById(clientId)
                .orElseThrow(() -> new CustomNotFoundException("Клиент : " + clientId + " не найден.")));

            if (clientToFind.isEmpty()) {
                throw new CustomNotFoundException("Данные Клиента : " + clientId + " пустые.");
            }

        Clients foundedClient = clientToFind.get();
            clientsRepository.delete(foundedClient);
            return ResponseEntity.status(HttpStatus.OK).body("Клиент : " + clientId + " успешно удален");
    }
}
