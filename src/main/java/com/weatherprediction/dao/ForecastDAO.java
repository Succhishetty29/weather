package com.weatherprediction.dao;

import com.weatherprediction.util.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ForecastDAO {
    public void saveQuery(String city, String userIP) {
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "INSERT INTO forecast_queries (city, query_date, user_ip) VALUES (?, CURRENT_TIMESTAMP, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, city);
            ps.setString(2, userIP);
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }
    
    public List<String> getQueryHistory() {
        List<String> history = new ArrayList<>();
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "SELECT city, query_date, user_ip FROM forecast_queries ORDER BY query_date DESC";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            while (rs.next()) {
                history.add(rs.getString("city") + " - " + rs.getTimestamp("query_date") + " - " + rs.getString("user_ip"));
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return history;
    }
}