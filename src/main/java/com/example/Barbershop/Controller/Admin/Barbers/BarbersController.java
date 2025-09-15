package com.example.Barbershop.Controller.Admin.Barbers;

import com.example.Barbershop.DTO.Barbers.*;
import com.example.Barbershop.Entity.Barbers.Barbers;
import com.example.Barbershop.Enums.Barbers.BarberStatus;
import com.example.Barbershop.Enums.Barbers.BarberType;
import com.example.Barbershop.Service.Admin.Interfaces.Barbers.BarbersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ru/admin/barbers")
public class BarbersController {

    private final BarbersService barbersService;

    @Autowired
    public BarbersController(BarbersService barbersService) {
        this.barbersService = barbersService;
    }

    @GetMapping
    @PreAuthorize("hasAnyAuthority('ADMIN' , 'MODERATOR' , 'CHIEF_ADMIN')")
    public ResponseEntity<Page<BarberMainInfoDTO>> getAllBarbers(@RequestParam(defaultValue = "0") int page,
                                                                 @RequestParam(defaultValue = "10") int size) {
        return barbersService.getAllBarbers(page, size);
    }

    @GetMapping("/{barbedId}")
    @PreAuthorize("hasAnyAuthority('ADMIN' , 'MODERATOR' , 'CHIEF_ADMIN')")
    public ResponseEntity<Page<BarberFullInfoWithServicesDTO>> getBarberById(@RequestParam(defaultValue = "0") int page,
                                                                             @RequestParam(defaultValue = "10") int size,
                                                                             @PathVariable Long barbedId) {
        return barbersService.getBarberById(page, size, barbedId);
    }

    @GetMapping("/status")
    @PreAuthorize("hasAnyAuthority('ADMIN' , 'MODERATOR' , 'CHIEF_ADMIN')")
    public ResponseEntity<Page<BarberMainInfoDTO>> getBarbersByStatus(@RequestParam(defaultValue = "0") int page,
                                                                      @RequestParam(defaultValue = "10") int size,
                                                                      @RequestParam BarberStatus status) {
        return barbersService.getBarbersByStatus(page, size, status);
    }

    @GetMapping("/type")
    @PreAuthorize("hasAnyAuthority('ADMIN' , 'MODERATOR' , 'CHIEF_ADMIN')")
    public ResponseEntity<Page<BarberMainInfoDTO>> getBarbersByType(@RequestParam(defaultValue = "0") int page,
                                                                    @RequestParam(defaultValue = "10") int size,
                                                                    @RequestParam BarberType type) {
        return barbersService.getBarbersByType(page, size, type);
    }

    @GetMapping("/search")
    @PreAuthorize("hasAnyAuthority('ADMIN' , 'MODERATOR' , 'CHIEF_ADMIN')")
    public ResponseEntity<BarberMainInfoDTO> getBarberByParameters(@RequestParam String name,
                                                                   @RequestParam String surname) {
        return barbersService.getBarberByNameAndSurname(name, surname);
    }

    @PostMapping("/create")
    @PreAuthorize("hasAnyAuthority('ADMIN' , 'MODERATOR' , 'CHIEF_ADMIN')")
    public ResponseEntity<String> createBarber(@RequestBody Barbers barber) {
        return barbersService.createBarber(barber);
    }

    @PostMapping("/create-list")
    @PreAuthorize("hasAnyAuthority('ADMIN' , 'CHIEF_ADMIN')")
    public ResponseEntity<List<Barbers>> createBarbersList(@RequestBody List<Barbers> barbers) {
        return barbersService.createBarberList(barbers);
    }

    @PostMapping("/add-service")
    @PreAuthorize("hasAnyAuthority('ADMIN' , 'MODERATOR' , 'CHIEF_ADMIN')")
    public ResponseEntity<BarberDTOAddService> addServiceToBarber(@RequestBody BarberDTOAddService dto) {
        return barbersService.addServiceToBarber(dto.getBarberId(), dto.getServiceId(), dto.getPrice(), dto.getDuration());
    }

    @DeleteMapping("/delete/service/{barberServiceId}")
    @PreAuthorize("hasAnyAuthority('ADMIN' , 'MODERATOR' , 'CHIEF_ADMIN')")
    public ResponseEntity<String> removeServiceFromBarber(@PathVariable Long barberServiceId) {
        return barbersService.removeServiceFromBarber(barberServiceId);
    }

    @PutMapping("/set/barbershop")
    @PreAuthorize("hasAnyAuthority('ADMIN' , 'MODERATOR' , 'CHIEF_ADMIN')")
    public ResponseEntity<AddBarberToBarbershopDTO> addBarbershopToBarber(@RequestBody AddBarberToBarbershopDTO dto) {
        return barbersService.addBarbershopToBarber(dto.getBarberId(), dto.getBarbershopId());
    }

    @PutMapping("/update/{barberId}")
    @PreAuthorize("hasAnyAuthority('ADMIN' , 'CHIEF_ADMIN')")
    public ResponseEntity<String> updateBarberById(@PathVariable Long barberId,
                                                   @RequestBody Barbers newBarberParameters) {
        return barbersService.updateBarberById(barberId, newBarberParameters);
    }

    @PutMapping("/update/type/{barberId}")
    @PreAuthorize("hasAnyAuthority('ADMIN' , 'CHIEF_ADMIN')")
    public ResponseEntity<String> updateBarberType(@PathVariable Long barberId,
                                                   @RequestParam BarberType type) {
        return barbersService.updateBarberTypeById(barberId, type);
    }

    @PutMapping("/update/status/{barberId}")
    @PreAuthorize("hasAnyAuthority('ADMIN' , 'CHIEF_ADMIN')")
    public ResponseEntity<String> updateBarberStatus(@PathVariable Long barberId,
                                                     @RequestParam BarberStatus status) {
        return barbersService.updateBarberStatusById(barberId, status);
    }

    @PutMapping("/update/service/{barberServiceId}")
    @PreAuthorize("hasAnyAuthority('ADMIN' , 'CHIEF_ADMIN')")
    public ResponseEntity<BarberServiceDTO> updateBarberService(@PathVariable Long barberServiceId,
                                                                @RequestBody BarberServiceDTO barberServiceDTO) {
        return barbersService.updateBarberService(barberServiceId,
                barberServiceDTO.getServicePrice(),
                barberServiceDTO.getServiceDuration());
    }

    @DeleteMapping("/delete/{barberId}")
    @PreAuthorize("hasAnyAuthority('ADMIN' , 'CHIEF_ADMIN')")
    public ResponseEntity<String> deleteBarber(@PathVariable Long barberId) {
        return barbersService.deleteBarberById(barberId);
    }


}
