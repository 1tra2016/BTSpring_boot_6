package com.example.demo.service;

import com.example.demo.dto.response.ZoneStatisticsResponse;

import java.util.List;

public interface ZoneService {
    List<ZoneStatisticsResponse> getZoneStatisticsV1();
    List<ZoneStatisticsResponse> getZoneStatisticsV2();
}
