package com.example.demo.controller;

import com.example.demo.dto.response.ZoneStatisticsResponse;
import com.example.demo.dto.wrapper.ApiResponse;
import com.example.demo.dto.wrapper.PageResponse;
import com.example.demo.service.ZoneService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class ZoneController {

    private final ZoneService zoneService;

    @GetMapping("/v1/zones/stats")
    public ApiResponse<List<ZoneStatisticsResponse>> getZoneStatsV1() {

        long start = System.currentTimeMillis();

        List<ZoneStatisticsResponse> data =
                zoneService.getZoneStatisticsV1();

        long end = System.currentTimeMillis();
        System.out.println("V1 Execution Time: " + (end - start) + " ms");

        ApiResponse<List<ZoneStatisticsResponse>> response =
                new ApiResponse<>();

        response.setSuccess(true);
        response.setMessage("Get zone statistics successfully (V1)");
        response.setData(data);

        return response;
    }

    @GetMapping("/v2/zones/stats")
    public ApiResponse<List<ZoneStatisticsResponse>> getZoneStatsV2() {

        long start = System.currentTimeMillis();

        List<ZoneStatisticsResponse> data =
                zoneService.getZoneStatisticsV2();

        long end = System.currentTimeMillis();
        System.out.println("V2 Execution Time: " + (end - start) + " ms");

        ApiResponse<List<ZoneStatisticsResponse>> response =
                new ApiResponse<>();

        response.setSuccess(true);
        response.setMessage("Get zone statistics successfully (V2)");
        response.setData(data);

        return response;
    }
}