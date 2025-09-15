package com.example.Barbershop.Repository.Clients;

import com.example.Barbershop.Entity.Clients.Clients;
import com.example.Barbershop.Enums.Clients.ClientsStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ClientsRepository extends JpaRepository<Clients, Long> {

    Optional<Clients> findByClientNameAndClientSurname(String name,String surname);

    Page<Clients> findByClientStatus(ClientsStatus status, Pageable pageable);

    boolean existsByClientNameAndClientSurnameAndClientMail(String name,String surname,String mail);

    Optional<Clients> findByClientNameAndClientSurnameAndClientMail(String name,String surname,String mail);

}
