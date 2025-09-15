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
public class AppointmentServiceDTO {

    private ServiceType serviceType;
    private String serviceName;
    private String serviceDescription;

    public static AppointmentServiceDTO fromEntity(Services service) {

        return new AppointmentServiceDTO(
                service.getServiceType(),
                service.getServiceName(),
                service.getServiceDescription()
        );

    }

}
