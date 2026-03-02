package com.example.demo.service;

import com.example.demo.dto.request.TicketRequest;
import com.example.demo.dto.response.TicketResponse;
import com.example.demo.dto.response.TicketSummaryResponse;
import com.example.demo.dto.wrapper.PageResponse;

import java.util.List;

public interface ParkingTicketService {

    TicketResponse checkIn(TicketRequest request);

    TicketResponse checkOut(Long vehicleId);

    PageResponse<TicketResponse> getPagedTickets(
            int page,
            int size,
            String sortBy,
            String direction
    );

    List<TicketSummaryResponse> getTodaySummary();
}