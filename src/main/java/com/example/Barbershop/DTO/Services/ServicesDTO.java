package com.example.Barbershop.DTO.Services;

import com.example.Barbershop.Entity.Services.Services;
import com.example.Barbershop.Enums.Service.ServiceType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
public class ServicesDTO {

    private String serviceName;
    private ServiceType serviceType;
    private String serviceDescription;


    public static ServicesDTO fromEntity(Services services) {

        return new ServicesDTO(
                services.getServiceName(),
                services.getServiceType(),
                services.getServiceDescription()
        );

    }

}
