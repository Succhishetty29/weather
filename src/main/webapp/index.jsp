<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Weather Prediction App</title>
    <link rel="stylesheet" href="<%= request.getContextPath() %>/css/style.css">  <!-- Use only this for CSS -->
</head>
<body>
    <div class="container">
        <div class="weather-icon">⛅</div>
        <h1>Weather Forecast</h1>
        <p class="subtitle">Get accurate 5-day weather predictions for any city</p>
        
        <form action="getPrediction" method="post">
            <div class="search-box">
                <input type="text" name="city" placeholder="Enter city name (e.g., London, Tokyo)" required autocomplete="off">
                <span class="search-icon">🔍</span>
            </div>
            <button type="submit" class="submit-btn">Get Weather Forecast</button>
        </form>
        
        <div class="divider">
            <span>OR</span>
        </div>
        
        <a href="<%= request.getContextPath() %>/getPrediction?action=history" class="history-link">  <!-- Add context path for reliability -->
            <span>📋</span>
            <span>View Search History</span>
        </a>
        
        <div class="features">
            <div class="feature">
                <div class="feature-icon">🌡️</div>
                <div class="feature-text">Temperature</div>
            </div>
            <div class="feature">
                <div class="feature-icon">💧</div>
                <div class="feature-text">Humidity</div>
            </div>
            <div class="feature">
                <div class="feature-icon">📅</div>
                <div class="feature-text">5-Day Forecast</div>
            </div>
        </div>
        
        <div class="footer">
            Powered by OpenWeatherMap API
        </div>
    </div>
</body>
</html>