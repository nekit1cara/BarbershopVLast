package com.example.Barbershop.Service.User.Interfaces.Barbershops;

import com.example.Barbershop.DTO.Barbershops.BarbershopsDTO;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;

public interface UserBarbershopsService {

    ResponseEntity<Page<BarbershopsDTO>> getAllBarbershops(int page, int size);

    ResponseEntity<BarbershopsDTO> getBarbershopById(Long barbershopId);

    ResponseEntity<BarbershopsDTO> getBarbershopByAddress(String barbershopAddress);


}
