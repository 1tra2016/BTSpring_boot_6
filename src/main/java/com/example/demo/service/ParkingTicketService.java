package com.example.demo.service;

import com.example.demo.dto.request.TicketRequest;
import com.example.demo.dto.response.TicketResponse;
import com.example.demo.dto.response.TicketSummaryResponse;
import com.example.demo.dto.wrapper.PageResponse;

import java.time.LocalDateTime;
import java.util.List;

public interface ParkingTicketService {

    TicketResponse checkIn(TicketRequest request);

    TicketResponse checkOut(Long vehicleId);

    List<TicketSummaryResponse> getTodaySummary();

    PageResponse<TicketResponse> getTicketHistory(
            String licensePlate,
            LocalDateTime fromDate,
            LocalDateTime toDate,
            int page,
            int size
    );
}