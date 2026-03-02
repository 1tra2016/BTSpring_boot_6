package com.example.demo.dto.response;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class ZoneStatisticsResponse {
    private Long id;
    private String name;
    private Integer capacity;
    private Long occupiedSlots;
    private Long availableSlots;
// phải là Long để count(*) trả về Long
// phải là Integer để nullable
    public  ZoneStatisticsResponse(Long id, String name, Integer capacity, Long ccupiedSlots, Long availableSlots) {
        this.id = id;
        this.name = name;
        this.capacity = capacity;
        this.occupiedSlots = ccupiedSlots;
        this.availableSlots = availableSlots;
    }
}
