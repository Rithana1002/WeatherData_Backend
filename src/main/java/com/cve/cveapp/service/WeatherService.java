package com.cve.cveapp.service;

import com.cve.cveapp.dto.TemperatureStatusDTO;
import com.cve.cveapp.dto.WeatherResponseDTO;
import com.cve.cveapp.entity.WeatherData;
import com.cve.cveapp.repository.WeatherRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;

@Service
public class WeatherService {

    @Autowired
    private WeatherRepository repository;

    // ================================
    // LOAD CSV ON STARTUP
    // ================================
    @PostConstruct
    public void loadCsvData() {
        try {

            if (repository.count() > 0) {
                System.out.println("Data already exists.");
                return;
            }

            ClassPathResource resource =
                    new ClassPathResource("testset.csv");

            BufferedReader br =
                    new BufferedReader(
                            new InputStreamReader(resource.getInputStream()));

            String line;
            br.readLine(); // skip header

            DateTimeFormatter formatter =
                    DateTimeFormatter.ofPattern("yyyyMMdd");

            while ((line = br.readLine()) != null) {

                if (line.trim().isEmpty()) continue;

                String[] data = line.split(",");
                if (data.length < 5) continue;

                String rawDate = data[0];
                String datePart = rawDate.substring(0, 8);

                LocalDate date =
                        LocalDate.parse(datePart, formatter);

                String condition = data[1];

                Double temperature =
                        data[2].isEmpty() ? null :
                                Double.parseDouble(data[2]);

                Integer humidity =
                        data[3].isEmpty() ? null :
                                Integer.parseInt(data[3]);

                Double pressure =
                        data[4].isEmpty() ? null :
                                Double.parseDouble(data[4]);

                WeatherData weather =
                        new WeatherData(date, condition,
                                temperature, humidity, pressure);

                repository.save(weather);
            }

            br.close();
            System.out.println("CSV loaded successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ================================
    // GET ALL
    // ================================
    public List<WeatherResponseDTO> getAllWeather() {

        return repository.findAll().stream()
                .map(data ->
                        new WeatherResponseDTO(
                                data.getCondition(),
                                data.getTemperature(),
                                data.getHumidity(),
                                data.getPressure()))
                .toList();
    }

    // ================================
    // GET BY DATE
    // ================================
    public List<WeatherResponseDTO> getWeatherByDate(LocalDate date) {

        return repository.findByDate(date).stream()
                .map(w ->
                        new WeatherResponseDTO(
                                w.getCondition(),
                                w.getTemperature(),
                                w.getHumidity(),
                                w.getPressure()))
                .toList();
    }

    // ================================
    // GET BY MONTH
    // ================================
    public List<WeatherResponseDTO> getWeatherByMonth(int month) {

        return repository.findAll().stream()
                .filter(w ->
                        w.getDate().getMonthValue() == month)
                .map(w ->
                        new WeatherResponseDTO(
                                w.getCondition(),
                                w.getTemperature(),
                                w.getHumidity(),
                                w.getPressure()))
                .toList();
    }

    // ================================
    // MONTHLY STATS
    // ================================
    public List<TemperatureStatusDTO> getMonthlyStats(int year) {

        List<WeatherData> allData = repository.findAll();
        List<TemperatureStatusDTO> result = new ArrayList<>();

        for (int month = 1; month <= 12; month++) {

            List<Double> temps = new ArrayList<>();

            for (WeatherData w : allData) {
                if (w.getDate().getYear() == year &&
                        w.getDate().getMonthValue() == month &&
                        w.getTemperature() != null) {

                    temps.add(w.getTemperature());
                }
            }

            if (temps.isEmpty()) continue;

            Collections.sort(temps);

            Double min = temps.get(0);
            Double max = temps.get(temps.size() - 1);

            Double median;
            int size = temps.size();

            if (size % 2 == 0) {
                median = (temps.get(size / 2 - 1)
                        + temps.get(size / 2)) / 2;
            } else {
                median = temps.get(size / 2);
            }

            result.add(
                    new TemperatureStatusDTO(month,
                            max, median, min));
        }

        return result;
    }
}