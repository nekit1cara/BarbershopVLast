package com.example.Barbershop.Security.Repository;

import com.example.Barbershop.Security.Entity.Administration;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface AdministrationRepository extends JpaRepository<Administration, UUID> {

    Optional<Administration> findByAdminUsername(String username);

    boolean existsByAdminUsername(String username);

}
