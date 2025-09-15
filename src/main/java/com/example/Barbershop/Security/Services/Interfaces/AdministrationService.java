package com.example.Barbershop.Security.Services.Interfaces;

import com.example.Barbershop.Security.AdminDTO.AdministrationDTO;
import com.example.Barbershop.Security.Entity.Administration;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;

import java.util.UUID;

public interface AdministrationService {

    ResponseEntity<Page<AdministrationDTO>> getAllAdmins(int page, int size);

    ResponseEntity<AdministrationDTO> getAdminById(UUID id);

    ResponseEntity<AdministrationDTO> getAdminByUsername(String username);

    ResponseEntity<AdministrationDTO> createAdmin(Administration admin);

    ResponseEntity<String> updateAdminById(UUID adminId, Administration newAdminInfo);

    ResponseEntity<String> updateAdminRoleById(UUID adminId, String role);

    ResponseEntity<String> deleteAdminById(UUID adminId);
}
