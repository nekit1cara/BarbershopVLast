package com.example.Barbershop.Repository.Barbers;

import com.example.Barbershop.Entity.Barbers.Barbers;
import com.example.Barbershop.Enums.Barbers.BarberStatus;
import com.example.Barbershop.Enums.Barbers.BarberType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface BarbersRepository extends JpaRepository<Barbers, Long> {

    Page<Barbers> findByBarberStatus(BarberStatus status, Pageable pageable);

    Page<Barbers> findByBarberType(BarberType type, Pageable pageable);

    Optional<Barbers> findByBarberNameAndBarberSurname(String name,String surname);

    boolean existsByBarberNameAndBarberSurnameAndBarberType(String name,String surname, BarberType type);

}
