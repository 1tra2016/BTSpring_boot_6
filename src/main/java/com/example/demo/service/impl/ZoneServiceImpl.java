package com.example.demo.service.impl;

import com.example.demo.dto.response.ZoneStatisticsResponse;
import com.example.demo.models.Zone;
import com.example.demo.repository.ParkingTicketRepository;
import com.example.demo.repository.ZoneRepository;
import com.example.demo.service.ZoneService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ZoneServiceImpl implements ZoneService {

    private final ZoneRepository zoneRepository;
    private final ParkingTicketRepository ticketRepository;

    @Override
    public List<ZoneStatisticsResponse> getZoneStatisticsV1() {

        List<Zone> zones = zoneRepository.findAll();
        List<ZoneStatisticsResponse> result = new ArrayList<>();

        for (Zone zone : zones) {

            Long occupied = ticketRepository
                    .countActiveTicketsByZoneId(zone.getId());

            Long available = zone.getCapacity() - occupied;

            result.add(new ZoneStatisticsResponse(
                    zone.getId(),
                    zone.getName(),
                    zone.getCapacity(),
                    occupied,
                    available
            ));
        }

        return result;
    }

    public List<ZoneStatisticsResponse> getZoneStatisticsV2() {
        return zoneRepository.getZoneStatistics();
    }
}
