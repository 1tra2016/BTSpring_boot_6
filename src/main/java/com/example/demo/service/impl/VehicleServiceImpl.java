package com.example.demo.service.impl;

import com.example.demo.dto.request.VehicleCreateRequest;
import com.example.demo.dto.response.VehicleResponse;
import com.example.demo.dto.wrapper.PageResponse;
import com.example.demo.models.Vehicle;
import com.example.demo.repository.VehicleRepository;
import com.example.demo.service.VehicleService;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

@Service
public class VehicleServiceImpl implements VehicleService {

    private final VehicleRepository vehicleRepository;

    public VehicleServiceImpl(VehicleRepository vehicleRepository) {
        this.vehicleRepository = vehicleRepository;
    }

    @Override
    public PageResponse<VehicleResponse> getPagedVehicles(
            int page,
            int size,
            String sortBy,
            String direction,
            String keyword
    ) {

        if (page < 0) {
            page = 0;
        }

        // 🔹 Xử lý sort
        Sort sort = Sort.unsorted();

        if (sortBy != null && direction != null) {
            Sort.Direction dir =
                    direction.equalsIgnoreCase("DESC")
                            ? Sort.Direction.DESC
                            : Sort.Direction.ASC;

            sort = Sort.by(dir, sortBy);
        }

        Pageable pageable = PageRequest.of(page, size, sort);

        Page<VehicleResponse> vehiclePage =
                vehicleRepository.findAllByKeyword(keyword, pageable);

        // 🔹 Không dùng builder
        PageResponse<VehicleResponse> response = new PageResponse<>();
        response.setItems(vehiclePage.getContent());
        response.setPage(vehiclePage.getNumber());
        response.setSize(vehiclePage.getSize());
        response.setTotalItems(vehiclePage.getTotalElements());
        response.setTotalPages(vehiclePage.getTotalPages());
        response.setIsLast(vehiclePage.isLast());

        return response;
    }

    @Override
    public VehicleResponse createVehicle(VehicleCreateRequest request) {

        Vehicle vehicle = new Vehicle();
        vehicle.setLicensePlate(request.getLicensePlate());
        vehicle.setColor(request.getColor());
        vehicle.setType(request.getVehicleType());

        vehicle = vehicleRepository.save(vehicle);

        return new VehicleResponse(
                vehicle.getId(),
                vehicle.getLicensePlate(),
                vehicle.getColor(),
                vehicle.getType()
        );
    }
}