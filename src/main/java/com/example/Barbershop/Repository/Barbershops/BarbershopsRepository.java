package com.example.Barbershop.Repository.Barbershops;

import com.example.Barbershop.Entity.Barbershops.Barbershops;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface BarbershopsRepository extends JpaRepository<Barbershops,Long> {

    Optional<Barbershops> findByAddress(String address);

    boolean existsByAddress(String address);
}
