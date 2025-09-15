package com.example.Barbershop.Service.Admin.Interfaces.Barbershops;

import com.example.Barbershop.DTO.Barbershops.BarbershopsDTO;
import com.example.Barbershop.Entity.Barbershops.Barbershops;
import com.example.Barbershop.Enums.Barbershops.BarberShopStatus;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;

public interface BarbershopsService {

    ResponseEntity<Page<BarbershopsDTO>> getAllBarbershops(int page, int size);

    ResponseEntity<BarbershopsDTO> getBarbershopById(Long barbershopId);

    ResponseEntity<BarbershopsDTO> getBarbershopByAddress(String barbershopAddress);

    ResponseEntity<BarbershopsDTO> createBarbershop(Barbershops barbershop);

    ResponseEntity<BarbershopsDTO> updateBarbershopById(Long barbershopId,Barbershops barbershop);

    ResponseEntity<String> updateBarbershopStatusById(Long barbershopId, BarberShopStatus status);

    ResponseEntity<String> deleteBarbershopById(Long barbershopId);

}
