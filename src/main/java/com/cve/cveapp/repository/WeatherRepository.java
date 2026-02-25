package com.cve.cveapp.repository;

import com.cve.cveapp.entity.WeatherData;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDateTime;
import java.util.List;

public interface WeatherRepository extends JpaRepository<WeatherData, Long> {

    List<WeatherData> findByDatetimeUtcBetween(
            LocalDateTime start,
            LocalDateTime end);
}