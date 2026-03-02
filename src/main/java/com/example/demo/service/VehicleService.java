package com.example.demo.service;

import com.example.demo.dto.request.VehicleCreateRequest;
import com.example.demo.dto.response.VehicleResponse;
import com.example.demo.dto.wrapper.PageResponse;

public interface VehicleService {

    PageResponse<VehicleResponse> getPagedVehicles(
            int page,
            int size,
            String sortBy,
            String direction,
            String keyword
    );

    VehicleResponse createVehicle(VehicleCreateRequest request);
}