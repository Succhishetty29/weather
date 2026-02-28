<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%
    @SuppressWarnings("unchecked")
    List<String> history = (List<String>) request.getAttribute("history");
%>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Query History - Weather App</title>
    <link rel="stylesheet" href="<%= request.getContextPath() %>/css/style.css">  <!-- Use only this -->
</head>
<body>
    <div class="container">
        <div class="history-icon">📜</div>
        <h1>Search History</h1>
        
        <% if (history != null && !history.isEmpty()) { %>
            <div class="stats">
                Total Queries: <strong><%= history.size() %></strong>
            </div>
            <ul class="history-list">
                <% for (String entry : history) { %>
                    <li class="history-item">🔍 <%= entry %></li>
                <% } %>
            </ul>
        <% } else { %>
            <div class="empty-state">
                <div class="empty-icon">🌍</div>
                <p class="empty-text">No search history yet. Start exploring weather forecasts!</p>
            </div>
        <% } %>
        
        <div class="btn-container">
            <a href="<%= request.getContextPath() %>/" class="btn-back">
                ← Back to Home
            </a>
        </div>
    </div>
</body>
</html>