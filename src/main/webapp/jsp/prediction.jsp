<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="com.weatherprediction.model.ForecastData" %>
<%
    ForecastData forecast = (ForecastData) request.getAttribute("forecast");
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Weather Forecast - Weather App</title>
    <link rel="stylesheet" href="<%= request.getContextPath() %>/css/style.css">  <!-- Use only this -->
</head>
<body>
    <div class="container">
        <% if (forecast != null && forecast.getForecasts() != null && !forecast.getForecasts().isEmpty()) { %>
            <div class="city-icon">🌍</div>
            <h1>5-Day Forecast for <%= forecast.getCity() %></h1>
            
            <div class="weather-summary">
                <h2 style="margin: 0 0 10px 0;">📊 Weather Overview</h2>
                <p style="margin: 0;">Next <%= forecast.getForecasts().size() %> days weather prediction</p>
            </div>
            
            <div class="forecast-grid">
                <% 
                    for (ForecastData.DailyForecast day : forecast.getForecasts()) { 
                        String description = day.getDescription().toLowerCase();
                        String icon = "⛅"; // default
                        
                        if (description.contains("clear") || description.contains("sun")) {
                            icon = "☀️";
                        } else if (description.contains("rain") || description.contains("drizzle")) {
                            icon = "🌧️";
                        } else if (description.contains("cloud")) {
                            icon = "☁️";
                        } else if (description.contains("snow")) {
                            icon = "❄️";
                        } else if (description.contains("storm") || description.contains("thunder")) {
                            icon = "⛈️";
                        } else if (description.contains("mist") || description.contains("fog")) {
                            icon = "🌫️";
                        }
                %>
                    <div class="forecast-card">
                        <div class="forecast-date"><%= day.getDate() %></div>
                        <div class="forecast-icon"><%= icon %></div>
                        <div class="forecast-temp"><%= String.format("%.1f", day.getTemp()) %>°C</div>
                        <div class="forecast-description"><%= day.getDescription() %></div>
                    </div>
                <% } %>
            </div>
            
        <% } else { %>
            <div class="error-state">
                <div class="error-icon">⚠️</div>
                <h2 style="color: #667eea;">Oops! Weather Data Not Available</h2>
                <p class="error-text">
                    We couldn't fetch the weather forecast. This could be due to:
                    <br><br>
                    - Invalid or expired API key<br>
                    - City name not found<br>
                    - Network connectivity issues<br>
                    - API service temporarily unavailable
                </p>
            </div>
        <% } %>
        
        <div class="btn-container">
            <a href="<%= request.getContextPath() %>/" class="btn btn-primary">
                ← Back to Home
            </a>
            <a href="<%= request.getContextPath() %>/getPrediction?action=history" class="btn btn-secondary">
                📜 View History
            </a>
        </div>
    </div>
</body>
</html>