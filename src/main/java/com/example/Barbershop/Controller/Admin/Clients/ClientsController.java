package com.example.Barbershop.Controller.Admin.Clients;

import com.example.Barbershop.DTO.Clients.ClientsDTO;
import com.example.Barbershop.Entity.Clients.Clients;
import com.example.Barbershop.Enums.Clients.ClientsStatus;
import com.example.Barbershop.Service.Admin.Interfaces.Clients.ClientsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ru/admin/clients")
public class ClientsController {

    private final ClientsService clientsService;

    @Autowired
    public ClientsController(ClientsService clientsService) {
        this.clientsService = clientsService;
    }


    @GetMapping
    public ResponseEntity<Page<ClientsDTO>> getAllClients(@RequestParam(defaultValue = "0") int page,
                                                          @RequestParam(defaultValue = "10") int size) {
        return clientsService.getAllClients(page, size);
    }

    @GetMapping("/{clientId}")
    @PreAuthorize("hasAnyAuthority('ADMIN' , 'MODERATOR' , 'CHIEF_ADMIN')")
    public ResponseEntity<ClientsDTO> getClientById(@PathVariable Long clientId) {
        return clientsService.getClientById(clientId);
    }

    @GetMapping("/search")
    @PreAuthorize("hasAnyAuthority('ADMIN' , 'MODERATOR' , 'CHIEF_ADMIN')")
    public ResponseEntity<ClientsDTO> getClientByParameters(@RequestParam String name,
                                                            @RequestParam String surname) {
        return clientsService.getClientByNameAndSurname(name, surname);
    }

    @GetMapping("/status")
    @PreAuthorize("hasAnyAuthority('ADMIN' , 'MODERATOR' , 'CHIEF_ADMIN')")
    public ResponseEntity<Page<ClientsDTO>> getClientsByStatus(@RequestParam(defaultValue = "0") int page,
                                                               @RequestParam(defaultValue = "10") int size,
                                                               @RequestParam ClientsStatus status) {
        return clientsService.getClientByStatus(page, size, status);
    }

    @PostMapping("/create")
    @PreAuthorize("hasAnyAuthority('ADMIN' ,  'CHIEF_ADMIN')")
    public ResponseEntity<ClientsDTO> createClient(@RequestBody Clients client) {
        return clientsService.createClient(client);
    }

    @PutMapping("/update/{clientId}")
    @PreAuthorize("hasAnyAuthority('ADMIN' ,  'CHIEF_ADMIN')")
    public ResponseEntity<String> updateClientById(@PathVariable Long clientId, @RequestBody Clients newClientInfo) {
        return clientsService.updateClientById(clientId, newClientInfo);
    }

    @DeleteMapping("/delete/{clientId}")
    @PreAuthorize("hasAnyAuthority('ADMIN' ,  'CHIEF_ADMIN')")
    public ResponseEntity<String> deleteClientById(@PathVariable Long clientId) {
        return clientsService.deleteClientById(clientId);
    }

}
