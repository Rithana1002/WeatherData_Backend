package com.cve.cveapp.controller;

import com.cve.cveapp.dto.TemperatureStatusDTO;
import com.cve.cveapp.dto.WeatherResponseDTO;
import com.cve.cveapp.service.WeatherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/weather")
public class WeatherController {

    @Autowired
    private WeatherService service;

    @GetMapping("/all")
    public List<WeatherResponseDTO> getAllWeather() {
        return service.getAllWeather();
    }

    @GetMapping("/date")
    public List<WeatherResponseDTO> getWeatherByDate(
            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate date) {

        return service.getWeatherByDate(date);
    }

    @GetMapping("/month")
    public List<WeatherResponseDTO> getWeatherByMonth(
            @RequestParam int month) {

        return service.getWeatherByMonth(month);
    }

    @GetMapping("/stats")
    public List<TemperatureStatusDTO> getMonthlyStats(
            @RequestParam int year) {

        return service.getMonthlyStats(year);
    }
}