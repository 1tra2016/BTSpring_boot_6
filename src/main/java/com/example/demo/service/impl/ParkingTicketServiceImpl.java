package com.example.demo.service.impl;

import com.example.demo.dto.request.TicketRequest;
import com.example.demo.dto.response.TicketResponse;
import com.example.demo.dto.response.TicketSummaryResponse;
import com.example.demo.dto.wrapper.PageResponse;
import com.example.demo.models.*;
import com.example.demo.repository.*;
import com.example.demo.service.ParkingTicketService;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class ParkingTicketServiceImpl implements ParkingTicketService {

    private final VehicleRepository vehicleRepository;
    private final ZoneRepository zoneRepository;
    private final ParkingTicketRepository parkingTicketRepository;

    public ParkingTicketServiceImpl(
            VehicleRepository vehicleRepository,
            ZoneRepository zoneRepository,
            ParkingTicketRepository parkingTicketRepository
    ) {
        this.vehicleRepository = vehicleRepository;
        this.zoneRepository = zoneRepository;
        this.parkingTicketRepository = parkingTicketRepository;
    }

    @Override
    @Transactional
    public TicketResponse checkIn(TicketRequest request) {

        Vehicle vehicle = vehicleRepository.findById(request.getVehicleId())
                .orElseThrow(() -> new RuntimeException("Vehicle not found"));

        Zone zone = zoneRepository.findById(request.getZoneId())
                .orElseThrow(() -> new RuntimeException("Zone not found"));

        if (zone.getOccupiedSpots() >= zone.getCapacity()) {
            throw new RuntimeException("Zone is full");
        }

        ParkingTicket ticket = new ParkingTicket();
        ticket.setVehicle(vehicle);
        ticket.setZone(zone);
        ticket.setCheckInTime(LocalDateTime.now());

        zone.setOccupiedSpots(zone.getOccupiedSpots() + 1);

        parkingTicketRepository.save(ticket);

        return new TicketResponse(
                ticket.getId(),
                vehicle.getLicensePlate(),
                zone.getName(),
                ticket.getCheckInTime(),
                ticket.getCheckOutTime()
        );
    }

    @Override
    @Transactional
    public TicketResponse checkOut(Long vehicleId) {

        ParkingTicket ticket = parkingTicketRepository
                .findTopByVehicleIdAndCheckOutTimeIsNullOrderByCheckInTimeDesc(vehicleId)
                .orElseThrow(() -> new RuntimeException("No active ticket found"));

        ticket.setCheckOutTime(LocalDateTime.now());

        Zone zone = ticket.getZone();
        zone.setOccupiedSpots(zone.getOccupiedSpots() - 1);

        return new TicketResponse(
                ticket.getId(),
                ticket.getVehicle().getLicensePlate(),
                zone.getName(),
                ticket.getCheckInTime(),
                ticket.getCheckOutTime()
        );
    }

    @Override
    public List<TicketSummaryResponse> getTodaySummary() {

        LocalDate today = LocalDate.now();

        LocalDateTime startOfDay = today.atStartOfDay();
        LocalDateTime endOfDay = today.plusDays(1).atStartOfDay();

        return parkingTicketRepository
                .findTodayTicketSummary(startOfDay, endOfDay);
    }

    @Override
    public PageResponse<TicketResponse> getTicketHistory(
            String licensePlate,
            LocalDateTime fromDate,
            LocalDateTime toDate,
            int page,
            int size
    ) {

        Pageable pageable = PageRequest.of(page, size);

        if (fromDate == null) {
            fromDate = LocalDateTime.of(2000,1,1,0,0);
        }

        if (toDate == null) {
            toDate = LocalDateTime.now();
        }

        if (licensePlate != null && licensePlate.trim().isEmpty()) {
            licensePlate = null;
        }

        Page<TicketResponse> ticketPage =
                parkingTicketRepository.findHistoryFullFilter(
                        licensePlate,
                        fromDate,
                        toDate,
                        pageable
                );

        return new PageResponse<>(
                ticketPage.getContent(),
                ticketPage.getNumber(),
                ticketPage.getSize(),
                ticketPage.getTotalElements(),
                ticketPage.getTotalPages(),
                ticketPage.isLast()
        );
    }

}