package com.example.demo.controller;

import com.example.demo.dto.request.VehicleCreateRequest;
import com.example.demo.dto.response.VehicleResponse;
import com.example.demo.dto.wrapper.ApiResponse;
import com.example.demo.dto.wrapper.PageResponse;
import com.example.demo.service.VehicleService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/vehicles")
public class VehicleController {

    private final VehicleService vehicleService;

    public VehicleController(VehicleService vehicleService) {
        this.vehicleService = vehicleService;
    }

    @PostMapping
    public ApiResponse<VehicleResponse> createVehicle(
            @RequestBody VehicleCreateRequest request
    ) {

        VehicleResponse data = vehicleService.createVehicle(request);

        ApiResponse<VehicleResponse> response = new ApiResponse<>();
        response.setSuccess(true);
        response.setMessage("Create vehicle successfully");
        response.setData(data);

        return response;
    }

    @GetMapping
    public ApiResponse<PageResponse<VehicleResponse>> getVehicles(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String sortBy,
            @RequestParam(required = false) String direction,
            @RequestParam(required = false) String keyword
    ) {

        PageResponse<VehicleResponse> data =
                vehicleService.getPagedVehicles(page, size, sortBy, direction, keyword);

        ApiResponse<PageResponse<VehicleResponse>> response = new ApiResponse<>();
        response.setSuccess(true);
        response.setMessage("Get vehicles successfully");
        response.setData(data);

        return response;
    }
}