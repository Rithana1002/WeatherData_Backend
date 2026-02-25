package com.cve.cveapp.dto;

public class TemperatureStatusDTO {

    private int month;
    private Double max;
    private Double median;
    private Double min;

    public TemperatureStatusDTO(int month,
                                Double max,
                                Double median,
                                Double min) {
        this.month = month;
        this.max = max;
        this.median = median;
        this.min = min;
    }

    public int getMonth() { return month; }
    public Double getMax() { return max; }
    public Double getMedian() { return median; }
    public Double getMin() { return min; }
}