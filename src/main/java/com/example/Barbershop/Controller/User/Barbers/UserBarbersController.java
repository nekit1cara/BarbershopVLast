package com.example.Barbershop.Controller.User.Barbers;

import com.example.Barbershop.DTO.Barbers.BarberFullInfoWithServicesDTO;
import com.example.Barbershop.DTO.Barbers.BarberMainInfoDTO;
import com.example.Barbershop.Enums.Barbers.BarberStatus;
import com.example.Barbershop.Enums.Barbers.BarberType;
import com.example.Barbershop.Service.User.Interfaces.Barbers.UserBarbersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ru/barbers")
public class UserBarbersController {

    private final UserBarbersService userBarbersService;

    @Autowired
    public UserBarbersController(UserBarbersService useruserBarbersService) {
        this.userBarbersService = useruserBarbersService;
    }

    @GetMapping
    public ResponseEntity<Page<BarberMainInfoDTO>> getAllBarbers(@RequestParam(defaultValue = "0") int page,
                                                                 @RequestParam(defaultValue = "10") int size) {
        return userBarbersService.getAllBarbers(page, size);
    }

    @GetMapping("/{barbedId}")
    public ResponseEntity<Page<BarberFullInfoWithServicesDTO>> getBarberById(@RequestParam(defaultValue = "0") int page,
                                                                             @RequestParam(defaultValue = "10") int size,
                                                                             @PathVariable Long barbedId) {
        return userBarbersService.getBarberById(page, size, barbedId);
    }

    @GetMapping("/status")
    public ResponseEntity<Page<BarberMainInfoDTO>> getBarbersByStatus(@RequestParam(defaultValue = "0") int page,
                                                                      @RequestParam(defaultValue = "10") int size,
                                                                      @RequestParam BarberStatus status) {
        return userBarbersService.getBarbersByStatus(page, size, status);
    }

    @GetMapping("/type")
    public ResponseEntity<Page<BarberMainInfoDTO>> getBarbersByType(@RequestParam(defaultValue = "0") int page,
                                                                    @RequestParam(defaultValue = "10") int size,
                                                                    @RequestParam BarberType type) {
        return userBarbersService.getBarbersByType(page, size, type);
    }

    @GetMapping("/search")
    public ResponseEntity<BarberMainInfoDTO> getBarberByParameters(@RequestParam String name,
                                                                   @RequestParam String surname) {
        return userBarbersService.getBarberByNameAndSurname(name, surname);
    }

}
