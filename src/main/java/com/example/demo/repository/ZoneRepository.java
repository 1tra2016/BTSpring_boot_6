package com.example.demo.repository;

import com.example.demo.dto.response.ZoneStatisticsResponse;
import com.example.demo.models.Zone;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface ZoneRepository extends JpaRepository<Zone, Long> {

    Optional<Zone> findByName(String name);

    @Query("""
        SELECT new com.example.demo.dto.response.ZoneStatisticsResponse(
            z.id,
            z.name,
            z.capacity,
            COUNT(t),
            (z.capacity - COUNT(t))
        )
        FROM Zone z
        LEFT JOIN ParkingTicket t
            ON t.zone.id = z.id
            AND t.checkOutTime IS NULL
        GROUP BY z.id, z.name, z.capacity
    """)
    List<ZoneStatisticsResponse> getZoneStatistics();
}