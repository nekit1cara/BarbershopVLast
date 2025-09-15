package com.example.Barbershop.Service.Admin.Impl.Barbershops;

import com.example.Barbershop.DTO.Barbershops.BarbershopsDTO;
import com.example.Barbershop.Entity.Barbershops.Barbershops;
import com.example.Barbershop.Enums.Barbershops.BarberShopStatus;
import com.example.Barbershop.Exceptions.Exceptions.CustomAlreadyExistException;
import com.example.Barbershop.Exceptions.Exceptions.CustomNotFoundException;
import com.example.Barbershop.Repository.Barbershops.BarbershopsRepository;
import com.example.Barbershop.Service.Admin.Interfaces.Barbershops.BarbershopsService;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class BarbershopServiceImpl implements BarbershopsService {


    private final BarbershopsRepository barbershopsRepository;


    @Autowired
    public BarbershopServiceImpl(BarbershopsRepository barbershopsRepository) {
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

    @Override
    public ResponseEntity<BarbershopsDTO> createBarbershop(Barbershops barbershop) {

            if (barbershopsRepository.existsByAddress(barbershop.getAddress())) {
                throw new CustomAlreadyExistException("Барбершоп по адресу: " + barbershop.getAddress() + " уже существует");
            }

        barbershop.setBarberShopStatus(BarberShopStatus.OPEN);
        barbershopsRepository.save(barbershop);

        BarbershopsDTO barbershopsDTO = BarbershopsDTO.fromEntity(barbershop);
            return ResponseEntity.status(HttpStatus.CREATED).body(barbershopsDTO);
    }

    @Override
    public ResponseEntity<BarbershopsDTO> updateBarbershopById(Long barbershopId, Barbershops newBarberShopValues) {

        Optional<Barbershops> barbershopToFind = Optional.ofNullable(barbershopsRepository.findById(barbershopId)
                .orElseThrow(() -> new CustomNotFoundException("Барбершоп : " + barbershopId + " не найден.")));

        if (barbershopToFind.isEmpty()) {
            throw new CustomNotFoundException("Данные барбашопа : " + barbershopId + " не найдены.");
        }

        Barbershops currentBarbershop = barbershopToFind.get();

            if (newBarberShopValues.getBarberShopStatus() != null) {
                currentBarbershop.setBarberShopStatus(newBarberShopValues.getBarberShopStatus());
            }
            if (newBarberShopValues.getAddress() != null) {
                currentBarbershop.setAddress(newBarberShopValues.getAddress());
            }
            if (newBarberShopValues.getPhone() != null) {
                currentBarbershop.setPhone(newBarberShopValues.getPhone());
            }
            if (newBarberShopValues.getOpeningTime() != null) {
                currentBarbershop.setOpeningTime(newBarberShopValues.getOpeningTime());
            }
            if (newBarberShopValues.getClosingTime() != null) {
                currentBarbershop.setClosingTime(newBarberShopValues.getClosingTime());
            }

        barbershopsRepository.save(currentBarbershop);

        BarbershopsDTO barbershopsDTO = BarbershopsDTO.fromEntity(currentBarbershop);
            return ResponseEntity.status(HttpStatus.CREATED).body(barbershopsDTO);

    }

    @Override
    public ResponseEntity<String> updateBarbershopStatusById(Long barbershopId, BarberShopStatus status) {

        Optional<Barbershops> barbershopToFind = Optional.ofNullable(barbershopsRepository.findById(barbershopId)
                .orElseThrow(() -> new CustomNotFoundException("Барбершоп : " + barbershopId + " не найден.")));

        if (barbershopToFind.isEmpty()) {
            throw new CustomNotFoundException("Данные барбашопа : " + barbershopId + " не найдены.");
        }

        Barbershops currentBarbershop = barbershopToFind.get();

            currentBarbershop.setBarberShopStatus(status);
            return ResponseEntity.status(HttpStatus.CREATED).body("Статус барбершопа : " + currentBarbershop.getAddress() + " успешно обновлен.");
    }

    @Override
    public ResponseEntity<String> deleteBarbershopById(Long barbershopId) {

        Optional<Barbershops> barbershopToFind = Optional.ofNullable(barbershopsRepository.findById(barbershopId)
                .orElseThrow(() -> new CustomNotFoundException("Барбершоп : " + barbershopId + " не найден.")));

        if (barbershopToFind.isEmpty()) {
            throw new CustomNotFoundException("Данные барбашопа : " + barbershopId + " не найдены.");
        }

        Barbershops currentBarbershop = barbershopToFind.get();

        barbershopsRepository.delete(currentBarbershop);
            return ResponseEntity.status(HttpStatus.OK).body("Барбершоп : " + barbershopId + " успешно удален.");

    }
}
