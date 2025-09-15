package com.example.Barbershop.Service.User.Impl.Barbershops;

import com.example.Barbershop.DTO.Barbershops.BarbershopsDTO;
import com.example.Barbershop.Entity.Barbershops.Barbershops;
import com.example.Barbershop.Exceptions.Exceptions.CustomNotFoundException;
import com.example.Barbershop.Repository.Barbershops.BarbershopsRepository;
import com.example.Barbershop.Service.User.Interfaces.Barbershops.UserBarbershopsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserBarbershopServiceImpl implements UserBarbershopsService {


    private final BarbershopsRepository barbershopsRepository;


    @Autowired
    public UserBarbershopServiceImpl(BarbershopsRepository barbershopsRepository) {
        this.barbershopsRepository = barbershopsRepository;
    }


    @Override
    public ResponseEntity<Page<BarbershopsDTO>> getAllBarbershops(int page, int size) {

        Pageable pageable = PageRequest.of(page, size);
        Page<Barbershops> barbershops = barbershopsRepository.findAll(pageable);
        Page<BarbershopsDTO> barbershopsDTO = barbershops.map(BarbershopsDTO::fromEntity);
        return ResponseEntity.status(HttpStatus.OK).body(barbershopsDTO);
    }

    @Override
    public ResponseEntity<BarbershopsDTO> getBarbershopById(Long barbershopId) {

        Optional<Barbershops> barbershopToFind = Optional.ofNullable(barbershopsRepository.findById(barbershopId)
                .orElseThrow(() -> new CustomNotFoundException("Барбершоп : " + barbershopId + " не найден.")));

        if (barbershopToFind.isEmpty()) {
            throw new CustomNotFoundException("Данные барбашопа : " + barbershopId + " не найдены.");
        }

        Barbershops foundedBarbershop = barbershopToFind.get();

        BarbershopsDTO barbershopsDTO = BarbershopsDTO.fromEntity(foundedBarbershop);
        return ResponseEntity.status(HttpStatus.CREATED).body(barbershopsDTO);

    }

    @Override
    public ResponseEntity<BarbershopsDTO> getBarbershopByAddress(String barbershopAddress) {

        Optional<Barbershops> barbershopToFind = Optional.ofNullable(barbershopsRepository.findByAddress(barbershopAddress)
                .orElseThrow(() -> new CustomNotFoundException("Барбершоп по адресу : " + barbershopAddress + " не найден.")));

        if (barbershopToFind.isEmpty()) {
            throw new CustomNotFoundException("Данные барбашопа по адресу: " + barbershopAddress + " не найдены.");
        }

        Barbershops foundedBarbershop = barbershopToFind.get();
        BarbershopsDTO barbershopsDTO = BarbershopsDTO.fromEntity(foundedBarbershop);
        return ResponseEntity.status(HttpStatus.OK).body(barbershopsDTO);
    }

}
