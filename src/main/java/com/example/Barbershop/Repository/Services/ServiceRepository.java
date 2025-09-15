package com.example.Barbershop.Repository.Services;

import com.example.Barbershop.Entity.Services.Services;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ServiceRepository extends JpaRepository<Services,Long> {

    boolean existsByServiceName(String serviceName);


}
