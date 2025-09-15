package com.example.Barbershop.Security.Services.Impl;

import com.example.Barbershop.Exceptions.Exceptions.CustomAlreadyExistException;
import com.example.Barbershop.Exceptions.Exceptions.CustomNotFoundException;
import com.example.Barbershop.Security.AdminDTO.AdministrationDTO;
import com.example.Barbershop.Security.Entity.Administration;
import com.example.Barbershop.Security.Repository.AdministrationRepository;
import com.example.Barbershop.Security.Services.Interfaces.AdministrationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
public class AdministrationServiceImpl implements AdministrationService {

    private final AdministrationRepository administrationRepository;

    private final PasswordEncoder passwordEncoder;

    @Autowired
    public AdministrationServiceImpl(AdministrationRepository administrationRepository,
                                     PasswordEncoder passwordEncoder) {
        this.administrationRepository = administrationRepository;
        this.passwordEncoder = passwordEncoder;
    }


    @Override
    public ResponseEntity<Page<AdministrationDTO>> getAllAdmins(int page, int size) {

        Pageable pageable = PageRequest.of(page, size);
        Page<Administration> administrations = administrationRepository.findAll(pageable);
        Page<AdministrationDTO> administrationDTO = administrations.map(AdministrationDTO::fromEntity);

        return ResponseEntity.status(HttpStatus.OK).body(administrationDTO);
    }

    @Override
    public ResponseEntity<AdministrationDTO> getAdminById(UUID id) {

        Optional<Administration> adminToFind = Optional.ofNullable(administrationRepository.findById(id)
                .orElseThrow(() -> new CustomNotFoundException("Администратор : " + id + " не найден.")));

        if (adminToFind.isEmpty()) {
            throw new CustomNotFoundException("Данные администратора : " + id + " пустые.");
        }

        Administration foundedAdmin = adminToFind.get();
        AdministrationDTO administrationDTO = AdministrationDTO.fromEntity(foundedAdmin);

        return ResponseEntity.status(HttpStatus.OK).body(administrationDTO);

    }

    @Override
    public ResponseEntity<AdministrationDTO> getAdminByUsername(String username) {


        Optional<Administration> adminToFind = Optional.ofNullable(administrationRepository.findByAdminUsername(username)
                .orElseThrow(() -> new CustomNotFoundException("Администратор : " + username + " не найден.")));

        if (adminToFind.isEmpty()) {
            throw new CustomNotFoundException("Данные администратора : " + username + " пустые.");
        }

        Administration foundedAdmin = adminToFind.get();
        AdministrationDTO administrationDTO = AdministrationDTO.fromEntity(foundedAdmin);
        return ResponseEntity.status(HttpStatus.OK).body(administrationDTO);
    }

    @Override
    public ResponseEntity<AdministrationDTO> createAdmin(Administration admin) {


        if (administrationRepository.existsByAdminUsername(admin.getAdminUsername())) {
            throw new CustomAlreadyExistException("Администратор : " + admin.getAdminUsername() + " уже существует.");
        }

        admin.setAdminPassword(passwordEncoder.encode(admin.getAdminPassword()));
        administrationRepository.save(admin);

        AdministrationDTO administrationDTO = AdministrationDTO.fromEntity(admin);
        return ResponseEntity.status(HttpStatus.CREATED).body(administrationDTO);
    }

    @Override
    public ResponseEntity<String> updateAdminById(UUID adminId, Administration newAdminInfo) {

        Optional<Administration> adminToFind = Optional.ofNullable(administrationRepository.findById(adminId)
                .orElseThrow(() -> new CustomNotFoundException("Администратор : " + adminId + " не найден.")));

        if (adminToFind.isEmpty()) {
            throw new CustomNotFoundException("Данные администратора : " + adminId + "не указаны.");
        }

        Administration foundedAdmin = adminToFind.get();

        if (newAdminInfo.getAdminUsername() != null) {
            foundedAdmin.setAdminUsername(newAdminInfo.getAdminUsername());
        }
        if (newAdminInfo.getAdminPassword() != null) {
            foundedAdmin.setAdminPassword(passwordEncoder.encode(newAdminInfo.getAdminPassword()));
        }
        if (newAdminInfo.getAdminRole() != null) {
            foundedAdmin.setAdminRole(newAdminInfo.getAdminRole());
        }

        administrationRepository.save(foundedAdmin);
        return ResponseEntity.status(HttpStatus.OK).body("Данные администратора : " + adminId + " успешно обновлены.");

    }

    @Override
    public ResponseEntity<String> updateAdminRoleById(UUID adminId, String role) {

        Optional<Administration> adminToFind = Optional.ofNullable(administrationRepository.findById(adminId)
                .orElseThrow(() -> new CustomNotFoundException("Администратор : " + adminId + " не найден.")));

            if (adminToFind.isEmpty()) {
                throw new CustomNotFoundException("Данные администратора : " + adminId + " пустые.");
            }

        Administration foundedAdmin = adminToFind.get();
            foundedAdmin.setAdminRole(role);
            administrationRepository.save(foundedAdmin);
            return ResponseEntity.status(HttpStatus.OK).body("Роль администратора : " + adminId + " успешно обновлена на : " + role);

    }

    @Override
    public ResponseEntity<String> deleteAdminById(UUID adminId) {


        Optional<Administration> adminToFind = Optional.ofNullable(administrationRepository.findById(adminId)
                .orElseThrow(() -> new CustomNotFoundException("Администратор : " + adminId + " не найден.")));

        if (adminToFind.isEmpty()) {
            throw new CustomNotFoundException("Данные администратора : " + adminId + "не указаны.");
        }

        Administration foundedAdmin = adminToFind.get();

        administrationRepository.delete(foundedAdmin);
        return ResponseEntity.status(HttpStatus.OK).body("Администратор : " + adminId + " успешно удален.");

    }
}
