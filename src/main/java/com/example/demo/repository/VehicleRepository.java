package com.example.demo.repository;


import com.example.demo.dto.response.VehicleResponse;
import com.example.demo.models.Vehicle;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;

public interface VehicleRepository extends JpaRepository<Vehicle, Long> {

    @Query("""
    SELECT new com.example.demo.dto.response.VehicleResponse(
        v.id,
        v.licensePlate,
        v.color,
        v.type
    )
    FROM Vehicle v
    WHERE (
        :keyword IS NULL
        OR LOWER(v.licensePlate) LIKE LOWER(CONCAT('%', CAST(:keyword as string), '%'))
    )
""")
    Page<VehicleResponse> findAllByKeyword(
            @Param("keyword") String keyword,
            Pageable pageable
    );
}