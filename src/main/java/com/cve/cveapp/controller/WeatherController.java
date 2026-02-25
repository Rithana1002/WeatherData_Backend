package com.cve.cveapp.controller;

import com.cve.cveapp.entity.WeatherData;
import com.cve.cveapp.repository.WeatherRepository;
import com.cve.cveapp.service.WeatherService;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.YearMonth;
import java.util.List;

@RestController
@RequestMapping("/weather")
public class WeatherController {

    private final WeatherService weatherService;
    private final WeatherRepository weatherRepository;

    public WeatherController(WeatherService weatherService,
                             WeatherRepository weatherRepository) {
        this.weatherService = weatherService;
        this.weatherRepository = weatherRepository;
    }

   
    @GetMapping("/load")
    public String loadCsvData() {
        weatherService.loadCsv();
        return "CSV data loaded successfully!";
    }

  
    @GetMapping("/list")
    public List<WeatherData> getAllData() {
        return weatherRepository.findAll();
    }

   
    @GetMapping("/date")
    public List<WeatherData> getByDate(@RequestParam String date) {

        LocalDate localDate = LocalDate.parse(date);

        LocalDateTime start = localDate.atStartOfDay();
        LocalDateTime end = localDate.atTime(23, 59, 59);

        return weatherRepository.findByDatetimeUtcBetween(start, end);
    }

    @GetMapping("/month")
    public List<WeatherData> getByMonth(
            @RequestParam int year,
            @RequestParam int month) {

        YearMonth yearMonth = YearMonth.of(year, month);

        LocalDateTime start = yearMonth.atDay(1).atStartOfDay();
        LocalDateTime end = yearMonth.atEndOfMonth().atTime(23, 59, 59);

        return weatherRepository.findByDatetimeUtcBetween(start, end);
    }

   
    @GetMapping("/year")
    public List<WeatherData> getByYear(@RequestParam int year) {

        LocalDateTime start = LocalDate.of(year, 1, 1).atStartOfDay();
        LocalDateTime end = LocalDate.of(year, 12, 31).atTime(23, 59, 59);

        return weatherRepository.findByDatetimeUtcBetween(start, end);
    }
}