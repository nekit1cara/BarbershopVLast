package com.example.Barbershop.Controller.Admin.Barbershop;

import com.example.Barbershop.DTO.Barbershops.BarbershopsDTO;
import com.example.Barbershop.Entity.Barbershops.Barbershops;
import com.example.Barbershop.Enums.Barbershops.BarberShopStatus;
import com.example.Barbershop.Service.Admin.Interfaces.Barbershops.BarbershopsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ru/admin/barbershops")
public class BarbershopController {

    private final BarbershopsService barbershopsService;

    @Autowired
    public BarbershopController(BarbershopsService barbershopsService) {
        this.barbershopsService = barbershopsService;
    }

    @GetMapping
    public ResponseEntity<Page<BarbershopsDTO>> getAllBarbershops(@RequestParam(defaultValue = "0") int page,
                                                                  @RequestParam(defaultValue = "10") int size) {
        return barbershopsService.getAllBarbershops(page,size);
    }

    @GetMapping("/{barbershopId}")
    @PreAuthorize("hasAnyAuthority('ADMIN' , 'MODERATOR' , 'CHIEF_ADMIN')")
    public ResponseEntity<BarbershopsDTO> getBarbershopById(@PathVariable Long barbershopId) {
        return barbershopsService.getBarbershopById(barbershopId);
    }

    @GetMapping("/address")
    @PreAuthorize("hasAnyAuthority('ADMIN' , 'MODERATOR' , 'CHIEF_ADMIN')")
    public ResponseEntity<BarbershopsDTO> getBarbershopByAddress(@RequestParam String address) {
        return barbershopsService.getBarbershopByAddress(address);
    }

    @PostMapping("/create")
    @PreAuthorize("hasAnyAuthority('ADMIN' ,  'CHIEF_ADMIN')")
    public ResponseEntity<BarbershopsDTO> createBarbershop(@RequestBody Barbershops barbershop) {
        return barbershopsService.createBarbershop(barbershop);
    }

    @PutMapping("/update/{barbershopId}")
    @PreAuthorize("hasAnyAuthority('ADMIN' ,  'CHIEF_ADMIN')")
    public ResponseEntity<BarbershopsDTO> updateBarbershopById(@PathVariable Long barbershopId,
                                                               @RequestBody Barbershops newBarbershopValues) {
        return barbershopsService.updateBarbershopById(barbershopId, newBarbershopValues);
    }

    @PostMapping("/update/status/{barbershopId}")
    @PreAuthorize("hasAnyAuthority('ADMIN' ,  'CHIEF_ADMIN')")
    public ResponseEntity<String> updateBarbershopStatus(@PathVariable Long barbershopId,
                                                         @RequestParam BarberShopStatus status) {
        return barbershopsService.updateBarbershopStatusById(barbershopId, status);
    }

    @DeleteMapping("/delete/{barbershopId}")
    @PreAuthorize("hasAnyAuthority('ADMIN' ,  'CHIEF_ADMIN')")
    public ResponseEntity<String> deleteBarbershopById(@PathVariable Long barbershopId) {
        return barbershopsService.deleteBarbershopById(barbershopId);
    }
}
