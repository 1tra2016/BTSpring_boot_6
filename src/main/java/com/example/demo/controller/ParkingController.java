package com.example.demo.controller;

import com.example.demo.dto.request.TicketRequest;
import com.example.demo.dto.response.TicketResponse;
import com.example.demo.dto.response.VehicleResponse;
import com.example.demo.dto.wrapper.ApiResponse;
import com.example.demo.dto.wrapper.PageResponse;
import com.example.demo.service.ParkingService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/tickets")
public class ParkingController {

    private final ParkingService parkingService;

    public ParkingController(ParkingService parkingService) {
        this.parkingService = parkingService;
    }

    @PostMapping("/check-in")
    public ApiResponse<TicketResponse> checkIn(@RequestBody TicketRequest request) {

        TicketResponse data = parkingService.checkIn(request);

        ApiResponse<TicketResponse> response = new ApiResponse<>();
        response.setSuccess(true);
        response.setMessage("Check-in successfully");
        response.setData(data);

        return response;
    }
    @PutMapping("/check-out/{vehicleId}")
    public ApiResponse<TicketResponse> checkOut(@PathVariable Long vehicleId) {

        TicketResponse data = parkingService.checkOut(vehicleId);

        ApiResponse<TicketResponse> response = new ApiResponse<>();
        response.setSuccess(true);
        response.setMessage("Check-out successfully");
        response.setData(data);

        return response;
    }
}