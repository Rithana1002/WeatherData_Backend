package com.cve.cveapp.service;

import com.cve.cveapp.entity.WeatherData;
import com.cve.cveapp.repository.WeatherRepository;
import com.opencsv.CSVReader;
import org.springframework.stereotype.Service;

import java.io.InputStreamReader;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
public class WeatherServiceImpl implements WeatherService {

    private final WeatherRepository repository;

    public WeatherServiceImpl(WeatherRepository repository) {
        this.repository = repository;
    }

    @Override
    public void loadCsv() {

        try {

          
            CSVReader reader = new CSVReader(
                    new InputStreamReader(
                            getClass().getResourceAsStream("/testset.csv")
                    )
            );

            List<String[]> rows = reader.readAll();

            System.out.println("Total rows found: " + rows.size());

            DateTimeFormatter formatter =
                    DateTimeFormatter.ofPattern("yyyyMMdd-HH:mm");

            for (int i = 1; i < rows.size(); i++) {

                String[] row = rows.get(i);

                WeatherData data = new WeatherData();

                // ✅ Parse Date
                String rawDate = row[0].trim();

                LocalDateTime dateTime = LocalDateTime.parse(rawDate, formatter);
                data.setDatetimeUtc(dateTime);

                // ✅ Set remaining fields safely
                data.setConds(row[1]);
                data.setDewptm(parseDouble(row[2]));
                data.setFog(parseInt(row[3]));
                data.setHail(parseInt(row[4]));
                data.setHeatindexm(parseDouble(row[5]));
                data.setHum(parseDouble(row[6]));
                data.setPrecipm(parseDouble(row[7]));
                data.setPressurem(parseDouble(row[8]));
                data.setRain(parseInt(row[9]));
                data.setSnow(parseInt(row[10]));
                data.setTempm(parseDouble(row[11]));
                data.setThunder(parseInt(row[12]));
                data.setTornado(parseInt(row[13]));
                data.setVism(parseDouble(row[14]));
                data.setWdird(parseDouble(row[15]));
                data.setWdire(row[16]);
                data.setWgustm(parseDouble(row[17]));
                data.setWindchillm(parseDouble(row[18]));
                data.setWspdm(parseDouble(row[19]));

                repository.save(data);
            }

            reader.close();

            System.out.println("CSV Data Inserted Successfully!");

        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("CSV load failed: " + e.getMessage());
        }
    }

    // ✅ Safe Double Parser
    private Double parseDouble(String value) {
        try {
            if (value == null) return null;

            value = value.trim();

            if (value.isEmpty() ||
                value.equalsIgnoreCase("N/A") ||
                value.equals("-9999"))
                return null;

            return Double.parseDouble(value);

        } catch (Exception e) {
            return null;
        }
    }

    // ✅ Safe Integer Parser
    private Integer parseInt(String value) {
        try {
            if (value == null) return null;

            value = value.trim();

            if (value.isEmpty() ||
                value.equalsIgnoreCase("N/A") ||
                value.equals("-9999"))
                return null;

            return Integer.parseInt(value);

        } catch (Exception e) {
            return null;
        }
    }
}