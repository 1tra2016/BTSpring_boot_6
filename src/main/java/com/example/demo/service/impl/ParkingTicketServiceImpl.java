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
    public PageResponse<TicketResponse> getPagedTickets(
            int page,
            int size,
            String sortBy,
            String direction
    ) {

        Sort sort = Sort.unsorted();

        if (sortBy != null && !sortBy.isEmpty()) {
            Sort.Direction dir = Sort.Direction.ASC;

            if ("desc".equalsIgnoreCase(direction)) {
                dir = Sort.Direction.DESC;
            }

            sort = Sort.by(dir, sortBy);
        }

        Pageable pageable = PageRequest.of(page, size, sort);

        Page<ParkingTicket> ticketPage = parkingTicketRepository.findAll(pageable);

        List<TicketResponse> items = ticketPage.getContent()
                .stream()
                .map(ticket -> new TicketResponse(
                        ticket.getId(),
                        ticket.getVehicle().getLicensePlate(),
                        ticket.getZone().getName(),
                        ticket.getCheckInTime(),
                        ticket.getCheckOutTime()
                ))
                .toList();

        // 4️⃣ Build PageResponse
        PageResponse<TicketResponse> response = new PageResponse<>();
        response.setItems(items);
        response.setPage(ticketPage.getNumber());
        response.setSize(ticketPage.getSize());
        response.setTotalPages(ticketPage.getTotalPages());

        return response;
    }

    @Override
    public List<TicketSummaryResponse> getTodaySummary() {

        LocalDate today = LocalDate.now();

        LocalDateTime startOfDay = today.atStartOfDay();
        LocalDateTime endOfDay = today.plusDays(1).atStartOfDay();

        return parkingTicketRepository
                .findTodayTicketSummary(startOfDay, endOfDay);
    }
}