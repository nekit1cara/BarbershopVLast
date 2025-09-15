package com.example.Barbershop.Controller.User.Barbershop;

import com.example.Barbershop.DTO.Barbershops.BarbershopsDTO;
import com.example.Barbershop.Service.User.Interfaces.Barbershops.UserBarbershopsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ru/barbershops")
public class UserBarbershopController {

    private final UserBarbershopsService userBarbershopsService;

    @Autowired
    public UserBarbershopController(UserBarbershopsService userBarbershopsService) {
        this.userBarbershopsService = userBarbershopsService;
    }

    @GetMapping
    public ResponseEntity<Page<BarbershopsDTO>> getAllBarbershops(@RequestParam(defaultValue = "0") int page,
                                                                  @RequestParam(defaultValue = "10") int size) {
        return userBarbershopsService.getAllBarbershops(page, size);
    }

    @GetMapping("/{barbershopId}")
    public ResponseEntity<BarbershopsDTO> getBarbershopById(@PathVariable Long barbershopId) {
        return userBarbershopsService.getBarbershopById(barbershopId);
    }

    @GetMapping("/address")
    public ResponseEntity<BarbershopsDTO> getBarbershopByAddress(@RequestParam String address) {
        return userBarbershopsService.getBarbershopByAddress(address);
    }

}
