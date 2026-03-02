package com.example.demo.dto.request;

import com.example.demo.enums.VehicleType;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class VehicleCreateRequest {

    private String licensePlate;
    private String color;
    private VehicleType vehicleType;
}