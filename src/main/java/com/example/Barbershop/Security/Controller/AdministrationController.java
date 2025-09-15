package com.example.Barbershop.Security.Controller;

import com.example.Barbershop.Security.AdminDTO.AdministrationDTO;
import com.example.Barbershop.Security.Entity.Administration;
import com.example.Barbershop.Security.Services.Interfaces.AdministrationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/ru/admin/administration")
public class AdministrationController {

    private final AdministrationService administrationService;

    @Autowired
    public AdministrationController(AdministrationService administrationService) {
        this.administrationService = administrationService;
    }

    @GetMapping
    @PreAuthorize("hasAnyAuthority('ADMIN' , 'MODERATOR' , 'CHIEF_ADMIN')")
    public ResponseEntity<Page<AdministrationDTO>> getAllAdmins(@RequestParam(defaultValue = "0") int page,
                                             @RequestParam(defaultValue = "10") int size) {
        return administrationService.getAllAdmins(page, size);
    }

    @GetMapping("/{adminId}")
    @PreAuthorize("hasAnyAuthority('ADMIN' , 'MODERATOR' , 'CHIEF_ADMIN')")
    public ResponseEntity<AdministrationDTO> getAdminById(@PathVariable UUID adminId) {
        return administrationService.getAdminById(adminId);
    }

    @GetMapping("/username")
    @PreAuthorize("hasAnyAuthority('ADMIN' , 'MODERATOR' , 'CHIEF_ADMIN')")
    public ResponseEntity<AdministrationDTO> getAdminByUsername(@RequestBody AdministrationDTO username) {
        return administrationService.getAdminByUsername(username.getAdminUsername());
    }

    @PostMapping("/create")
    @PreAuthorize("hasAuthority('CHIEF_ADMIN')")
    public ResponseEntity<AdministrationDTO> createAdmin(@RequestBody Administration admin) {
        return administrationService.createAdmin(admin);
    }

    @PutMapping("/update/{adminId}")
    @PreAuthorize("hasAuthority('CHIEF_ADMIN')")
    public ResponseEntity<String> updateAdminById(@PathVariable UUID adminId,
                                                  @RequestBody Administration newAdminInfo) {
        return administrationService.updateAdminById(adminId, newAdminInfo);
    }

    @PutMapping("/update/role/{adminId}")
    @PreAuthorize("hasAuthority('CHIEF_ADMIN')")
    public ResponseEntity<String> updateAdminRoleById(@PathVariable UUID adminId, @RequestBody AdministrationDTO dto) {
        return  administrationService.updateAdminRoleById(adminId,dto.getAdminRole());
    }

    @DeleteMapping("/delete/{adminId}")
    @PreAuthorize("hasAuthority('CHIEF_ADMIN')")
    public ResponseEntity<String> deleteAdminById(@PathVariable UUID adminId) {
        return administrationService.deleteAdminById(adminId);
    }

}
