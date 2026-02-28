package com.weatherprediction.model;

import java.util.List;

public class ForecastData {
    private String city;
    private List<DailyForecast> forecasts;

    public static class DailyForecast {
        private String date;
        private double temp;
        private String description;

        // Getters and setters
        public String getDate() { return date; }
        public void setDate(String date) { this.date = date; }
        public double getTemp() { return temp; }
        public void setTemp(double temp) { this.temp = temp; }
        public String getDescription() { return description; }
        public void setDescription(String description) { this.description = description; }
    }

    // Getters and setters
    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }
    public List<DailyForecast> getForecasts() { return forecasts; }
    public void setForecasts(List<DailyForecast> forecasts) { this.forecasts = forecasts; }
}