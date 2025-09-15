package com.example.Barbershop.Service.User.Impl.Barbers;


import com.example.Barbershop.DTO.Barbers.BarberFullInfoWithServicesDTO;
import com.example.Barbershop.DTO.Barbers.BarberMainInfoDTO;
import com.example.Barbershop.Entity.Barbers.BarberService;
import com.example.Barbershop.Entity.Barbers.Barbers;
import com.example.Barbershop.Enums.Barbers.BarberStatus;
import com.example.Barbershop.Enums.Barbers.BarberType;
import com.example.Barbershop.Exceptions.Exceptions.CustomNotFoundException;
import com.example.Barbershop.Repository.Barbers.BarberServiceRepository;
import com.example.Barbershop.Repository.Barbers.BarbersRepository;
import com.example.Barbershop.Service.User.Interfaces.Barbers.UserBarbersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Service
public class UserBarberServiceImpl implements UserBarbersService {

    private final BarbersRepository barbersRepository;

    private final BarberServiceRepository barberServiceRepository;

    @Autowired
    public UserBarberServiceImpl(BarbersRepository barbersRepository,
                                 BarberServiceRepository barberServiceRepository) {
        this.barberServiceRepository = barberServiceRepository;
        this.barbersRepository = barbersRepository;
    }

    @Override
    //BarberMainInfoDTO
    public ResponseEntity<Page<BarberMainInfoDTO>> getAllBarbers(int page, int size) {

        Pageable pageable = PageRequest.of(page, size);
        Page<Barbers> barbers = barbersRepository.findAll(pageable);

        if (barbers.isEmpty()) {
            throw new CustomNotFoundException("Барберы не найдены.");
        }

        Page<BarberMainInfoDTO> listBarbersDTOPage = barbers.map(BarberMainInfoDTO::fromEntity);

        return ResponseEntity.status(HttpStatus.OK).body(listBarbersDTOPage);
    }

    @Transactional
    @Override
    public ResponseEntity<Page<BarberFullInfoWithServicesDTO>> getBarberById(int page, int size, Long barberId) {
        Barbers barber = barbersRepository.findById(barberId).orElseThrow(() -> new CustomNotFoundException("Барбер :  " + barberId + " не найден."));

        Pageable pageable = PageRequest.of(page, size);
        Page<BarberService> barberService = barberServiceRepository.findByBarbers(barber, pageable);

        Page<BarberFullInfoWithServicesDTO> barberFullInfoDTO = barberService
                .map(bs -> BarberFullInfoWithServicesDTO.fromEntity(barber, bs, bs.getServices()));

//
        return ResponseEntity.status(HttpStatus.OK).body(barberFullInfoDTO);
    }

    @Override
    public ResponseEntity<Page<BarberMainInfoDTO>> getBarbersByStatus(int page, int size, BarberStatus status) {

        Pageable pageable = PageRequest.of(page, size);
        Page<Barbers> barbers = barbersRepository.findByBarberStatus(status, pageable);

        if (barbers.isEmpty()) {
            throw new CustomNotFoundException("Барберы по стататусу : " + status + " не найдены.");
        }

        Page<BarberMainInfoDTO> barbersByStatus = barbers.map(BarberMainInfoDTO::fromEntity);

        return ResponseEntity.status(HttpStatus.OK).body(barbersByStatus);
    }

    @Override
    public ResponseEntity<Page<BarberMainInfoDTO>> getBarbersByType(int page, int size, BarberType type) {

        Pageable pageable = PageRequest.of(page, size);
        Page<Barbers> barbers = barbersRepository.findByBarberType(type, pageable);

        if (barbers.isEmpty()) {
            throw new CustomNotFoundException("Барберы по рангу : " + type + " не найдены.");
        }

        Page<BarberMainInfoDTO> barbersByType = barbers.map(BarberMainInfoDTO::fromEntity);

        return ResponseEntity.status(HttpStatus.OK).body(barbersByType);
    }

    @Override
    public ResponseEntity<BarberMainInfoDTO> getBarberByNameAndSurname(String name, String surname) {

        Barbers barber = barbersRepository.findByBarberNameAndBarberSurname(name, surname)
                .orElseThrow(() -> new CustomNotFoundException("Барбер    : " + name + " " + surname + " не найден."));

        BarberMainInfoDTO barberByParameters = BarberMainInfoDTO.fromEntity(barber);

        return ResponseEntity.status(HttpStatus.OK).body(barberByParameters);
    }

}
