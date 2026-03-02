package com.example.demo.dto.response;

import com.example.demo.enums.VehicleType;
import lombok.*;

@Getter
@Setter
public class VehicleResponse {

    private Long id;
    private String licensePlate;
    private String color;
    private VehicleType type;

    public VehicleResponse(Long id, String licensePlate, String color, VehicleType vehicleType) {
        this.id = id;
        this.licensePlate = licensePlate;
        this.color = color;
        this.type = vehicleType;
    }
}