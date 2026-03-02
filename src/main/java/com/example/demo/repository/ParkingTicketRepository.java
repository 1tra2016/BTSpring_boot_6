package com.example.demo.repository;

import com.example.demo.dto.response.TicketResponse;
import com.example.demo.dto.response.TicketSummaryResponse;
import com.example.demo.models.ParkingTicket;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface ParkingTicketRepository extends JpaRepository<ParkingTicket, Long> {

    Optional<ParkingTicket>
    findTopByVehicleIdAndCheckOutTimeIsNullOrderByCheckInTimeDesc(Long vehicleId);

    @Query("""
    SELECT new com.example.demo.dto.response.TicketSummaryResponse(
        t.id,
        t.vehicle.licensePlate,
        t.zone.name,
        t.checkInTime,
        t.checkOutTime
    )
    FROM ParkingTicket t
    WHERE t.checkInTime >= :startOfDay
      AND t.checkInTime < :endOfDay
""")
    List<TicketSummaryResponse> findTodayTicketSummary(
            @Param("startOfDay") LocalDateTime startOfDay,
            @Param("endOfDay") LocalDateTime endOfDay
    );

    @Query("""
        SELECT COUNT(t)
        FROM ParkingTicket t
        WHERE t.zone.id = :zoneId
        AND t.checkOutTime IS NULL
    """)
    Long countActiveTicketsByZoneId(Long zoneId);

    @Query("""
    SELECT new com.example.demo.dto.response.TicketResponse(
        t.id,
        v.licensePlate,
        z.name,
        t.checkInTime,
        t.checkOutTime
    )
    FROM ParkingTicket t
    JOIN t.vehicle v
    JOIN t.zone z
    WHERE (:licensePlate IS NULL OR v.licensePlate = :licensePlate)
    AND t.checkInTime BETWEEN :fromDate AND :toDate
    ORDER BY t.checkInTime DESC
""")
    Page<TicketResponse> findHistoryFullFilter(
            String licensePlate,
            LocalDateTime fromDate,
            LocalDateTime toDate,
            Pageable pageable
    );
}