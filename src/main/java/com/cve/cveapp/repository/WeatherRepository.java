package com.cve.cveapp.repository;

import com.cve.cveapp.entity.WeatherData;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.time.LocalDate;
import java.util.List;

public interface WeatherRepository extends MongoRepository<WeatherData, String> {

    List<WeatherData> findByDate(LocalDate date);
}