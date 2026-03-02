package com.example.demo.dto.response;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class TicketResponse {

    private Long id;
    private String licensePlate;
    private String zoneName;
    private LocalDateTime checkInTime;
    private LocalDateTime checkOutTime;

    public TicketResponse(Long id, String licensePlate, String name, LocalDateTime checkInTime, LocalDateTime checkOutTime) {
        this.id = id;
        this.licensePlate = licensePlate;
        this.zoneName = name;
        this.checkInTime = checkInTime;
        this.checkOutTime = checkOutTime;
    }
}