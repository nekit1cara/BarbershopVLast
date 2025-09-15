package com.example.Barbershop.Security.AdminDTO;

import com.example.Barbershop.Security.Entity.Administration;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
public class AdministrationDTO {


    private UUID id;

    private String adminUsername;

    private String adminPassword;

    private String adminRole;


    public static AdministrationDTO fromEntity(Administration administration) {

        return new AdministrationDTO(
                administration.getId(),
                administration.getAdminUsername(),
                administration.getAdminPassword(),
                administration.getAdminRole()
        );

    }

}
