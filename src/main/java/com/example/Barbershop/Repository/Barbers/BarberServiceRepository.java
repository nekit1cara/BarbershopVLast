package com.example.Barbershop.Repository.Barbers;

import com.example.Barbershop.Entity.Barbers.BarberService;
import com.example.Barbershop.Entity.Barbers.Barbers;
import com.example.Barbershop.Entity.Services.Services;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface BarberServiceRepository extends JpaRepository<BarberService, Long> {

    Page<BarberService> findByBarbers(Barbers barbers, Pageable pageable);

    Optional<BarberService> findByBarbersAndServices(Optional<Barbers> barbers, Optional<Services> services);

}
