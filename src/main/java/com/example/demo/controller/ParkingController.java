package com.example.demo.controller;

import com.example.demo.dto.request.TicketRequest;
import com.example.demo.dto.response.TicketResponse;
import com.example.demo.dto.response.TicketSummaryResponse;
import com.example.demo.dto.wrapper.ApiResponse;
import com.example.demo.dto.wrapper.PageResponse;
import com.example.demo.service.ParkingTicketService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/v1/tickets")
public class ParkingController {

    private final ParkingTicketService parkingTicketService;

    public ParkingController(ParkingTicketService parkingTicketService) {
        this.parkingTicketService = parkingTicketService;
    }

    @PostMapping("/check-in")
    public ApiResponse<TicketResponse> checkIn(@RequestBody TicketRequest request) {

        TicketResponse data = parkingTicketService.checkIn(request);

        ApiResponse<TicketResponse> response = new ApiResponse<>();
        response.setSuccess(true);
        response.setMessage("Check-in successfully");
        response.setData(data);

        return response;
    }

    @PutMapping("/check-out/{vehicleId}")
    public ApiResponse<TicketResponse> checkOut(@PathVariable Long vehicleId) {

        TicketResponse data = parkingTicketService.checkOut(vehicleId);

        ApiResponse<TicketResponse> response = new ApiResponse<>();
        response.setSuccess(true);
        response.setMessage("Check-out successfully");
        response.setData(data);

        return response;
    }

    @GetMapping("/summary")
    public ApiResponse<List<TicketSummaryResponse>> getTodaySummary() {

        List<TicketSummaryResponse> data =
                parkingTicketService.getTodaySummary();

        ApiResponse<List<TicketSummaryResponse>> response =
                new ApiResponse<>();

        response.setSuccess(true);
        response.setMessage("Get today ticket summary successfully");
        response.setData(data);

        return response;
    }

    @GetMapping("/history")
    public ApiResponse<PageResponse<TicketResponse>> getTicketHistory(
            @RequestParam(required = false) String licensePlate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
            LocalDateTime fromDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
            LocalDateTime toDate,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {

        PageResponse<TicketResponse> data =
                parkingTicketService.getTicketHistory(
                        licensePlate,
                        fromDate,
                        toDate,
                        page,
                        size
                );

        ApiResponse<PageResponse<TicketResponse>> response =
                new ApiResponse<>();

        response.setSuccess(true);
        response.setMessage("Get ticket history successfully");
        response.setData(data);

        return response;
    }
}