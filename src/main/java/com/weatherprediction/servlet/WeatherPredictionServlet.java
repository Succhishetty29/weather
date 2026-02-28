package com.weatherprediction.servlet;

import com.weatherprediction.dao.ForecastDAO;
import com.weatherprediction.model.ForecastData;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import jakarta.servlet.ServletException;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URI;  // This is the missing import
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

public class WeatherPredictionServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private static final String API_KEY = "ebbcc7f141b78b647b2db6b31ea25468"; // Replace with real key
    private static final String BASE_URL = "http://api.openweathermap.org/data/2.5/forecast?q=%s&appid=%s&units=metric";

    private ForecastData getForecast(String city) {
        HttpURLConnection conn = null;
        try {
            String urlString = String.format(BASE_URL, city, API_KEY);
            URL url = URI.create(urlString).toURL(); // This line now works with import above
            conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");
            
            StringBuilder response = new StringBuilder();
            try (BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()))) {
                String inputLine;
                while ((inputLine = in.readLine()) != null) {
                    response.append(inputLine);
                }
            }
            
            JsonObject json = JsonParser.parseString(response.toString()).getAsJsonObject();
            ForecastData data = new ForecastData();
            data.setCity(json.get("city").getAsJsonObject().get("name").getAsString());
            
            List<ForecastData.DailyForecast> forecasts = new ArrayList<>();
            JsonArray list = json.getAsJsonArray("list");
            for (int i = 0; i < Math.min(list.size(), 40); i += 8) {
                JsonObject item = list.get(i).getAsJsonObject();
                ForecastData.DailyForecast daily = new ForecastData.DailyForecast();
                daily.setDate(item.get("dt_txt").getAsString().split(" ")[0]);
                daily.setTemp(item.getAsJsonObject("main").get("temp").getAsDouble());
                daily.setDescription(item.getAsJsonArray("weather").get(0).getAsJsonObject().get("description").getAsString());
                forecasts.add(daily);
            }
            data.setForecasts(forecasts);
            return data;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } finally {
            if (conn != null) {
                conn.disconnect();
            }
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        System.out.println("doGet called with action: " + request.getParameter("action"));
        String action = request.getParameter("action");
        if ("history".equals(action)) {
            ForecastDAO dao = new ForecastDAO();
            List<String> history = dao.getQueryHistory();
            System.out.println("History size: " + (history != null ? history.size() : "null"));
            request.setAttribute("history", history);
            RequestDispatcher dispatcher = request.getRequestDispatcher("jsp/history.jsp");
            dispatcher.forward(request, response);
        } else {
            response.sendRedirect("index.jsp");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        String city = request.getParameter("city");
        System.out.println("doPost called for city: " + city);
        ForecastData forecast = getForecast(city);
        
        if (forecast != null) {
            ForecastDAO dao = new ForecastDAO();
            String userIP = request.getRemoteAddr();
            dao.saveQuery(city, userIP);
            System.out.println("Forecast saved for " + city);
        } else {
            System.out.println("Forecast fetch failed for " + city);
        }
        
        request.setAttribute("forecast", forecast);
        RequestDispatcher dispatcher = request.getRequestDispatcher("jsp/prediction.jsp");
        dispatcher.forward(request, response);
    }
}