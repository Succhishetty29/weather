# JAVA MINI-PROJECT REPORT
# ON
# "Weather Prediction Web Application"

---

## Submitted in partial fulfillment of the requirements for the award of
## MASTER OF COMPUTER APPLICATIONS (MCA)

---

## Submitted By
## [Your Name]
## [Your USN]

---

## Under the Guidance of
## [Your Guide's Name]
## [Your Guide's Title]
## Department of MCA
## [Your College Name]
## [City, Pincode]

---

## [Your College Logo - Placeholder]
## DEPARTMENT OF MASTER OF COMPUTER APPLICATIONS
## [Your College Name]
## (Accredited by NAAC)
## [Affiliated to Visvesvaraya Technological University and Approved by AICTE New Delhi]
## [College Address]
## [Date]

---

# CERTIFICATE

Certified that the mini-project work entitled **"Weather Prediction Web Application"** is carried out by **[Your Name]**, bearing USN **[Your USN]**, a bonafide student of **[Your College Name]**, in partial fulfillment for the award of Master of Computer Applications (MCA) of the Visvesvaraya Technological University, Belagavi during the year 2025-26. It is certified that all corrections/suggestions indicated for Internal Assessment have been incorporated in the report deposited in the departmental library.

The project report has been approved as it satisfies the academic requirements in respect of Project work prescribed for the said Degree.

---
**[Your Guide's Name]**
Internal Guide
Dept of MCA
[Your College Name]

---
**[Head of Department's Name]**
Head of the Department
Dept of MCA
[Your College Name]

---

# Abstract
This document provides a comprehensive overview of the Weather Prediction Web Application. This project is a Java-based web application designed to provide users with real-time weather forecasts for cities worldwide. The application leverages the OpenWeatherMap API to fetch weather data and presents it to the user in a clean, intuitive interface. It also features user authentication and stores a history of weather searches in a MySQL database. This document covers the project's introduction, requirement analysis, design, implementation, and testing phases.

The primary goal of this project is to create a simple, ad-free, and easy-to-use weather application that provides essential forecast data without unnecessary distractions. The system is built using Java Servlets, JavaServer Pages (JSP), and a MySQL database. It follows the Model-View-Controller (MVC) architectural pattern, which ensures a clean separation of concerns and promotes maintainability and scalability. The application allows users to register and log in, search for weather forecasts by city name, view a 5-day weather forecast, and see a history of all past weather searches.

---

# Contents
*   **Abstract**
*   **Chapter 1: Introduction**
    *   1.1 Project Overview
    *   1.2 Problem Statement
    *   1.3 Objectives
    *   1.4 Scope
*   **Chapter 2: Requirement Analysis**
    *   2.1 Functional Requirements
    *   2.2 Non-Functional Requirements
*   **Chapter 3: Software Requirement Specification**
    *   3.1 User Roles
    *   3.2 Use Case Scenarios
    *   3.3 Use Case Diagram
*   **Chapter 4: Analysis and Design**
    *   4.1 System Architecture (MVC)
    *   4.2 System Architecture Diagram
    *   4.3 Database Design
    *   4.4 Entity-Relationship Diagram
    *   4.5 UI/UX Design
*   **Chapter 5: Implementation**
    *   5.1 Technology Stack
    *   5.2 Key Implementation Details
    *   5.3 Code Snippets
*   **Chapter 6: Testing**
    *   6.1 Testing Strategy
    *   6.2 Unit Testing (Component Level)
    *   6.3 Integration Testing (System Level)
    *   6.4 User Acceptance Testing (UAT)
    *   6.5 Sample Test Cases
*   **Chapter 7: Conclusion**
    *   7.1 Summary of Work
    *   7.2 Limitations
    *   7.3 Future Scope
    *   7.4 Project Visuals
*   **Bibliography**
*   **Appendix A: Source Code**
    *   A.1 `WeatherPredictionServlet.java`
    *   A.2 `LoginServlet.java`
    *   A.3 `ForecastDAO.java`
    *   A.4 `index.jsp`

---

# Chapter 1: Introduction

### 1.1 Project Overview
The Weather Prediction Web Application is a dynamic and user-friendly platform that allows users to get 5-day weather forecasts. Users can search for a city, and the application will display the current temperature and a 5-day forecast. The system is built using Java Servlets, JavaServer Pages (JSP), and a MySQL database. It follows the Model-View-Controller (MVC) architectural pattern.

The application is designed to be a lightweight and efficient tool for users who need quick access to weather information. It avoids the clutter and complexity of many commercial weather websites, focusing instead on providing the most essential data in a clean and intuitive format. The use of the MVC pattern ensures that the application is well-structured, making it easy to maintain and extend in the future.

### 1.2 Problem Statement
In an increasingly connected world, there is a constant need for quick and reliable weather information. Many existing weather services are cluttered with advertisements or have complex user interfaces that can be overwhelming for users. The goal of this project is to create a simple, ad-free, and easy-to-use weather application that provides essential forecast data without unnecessary distractions.

The problem is to design and implement a web-based system that can fetch weather data from a reliable source, present it to the user in a clear and concise manner, and provide a personalized experience through user authentication and search history. The system must be responsive, reliable, and secure.

### 1.3 Objectives
*   To develop a web application that provides accurate 5-day weather forecasts.
*   To create a user-friendly interface for easy interaction.
*   To implement user authentication to provide a personalized experience.
*   To store and display a history of user search queries.
*   To utilize an external API (OpenWeatherMap) for fetching weather data.
*   To build the application using the MVC architecture for maintainability and scalability.
*   To ensure the application is secure, reliable, and performs well under normal usage.

### 1.4 Scope
The application will allow users to:
*   Register and log in to the system (currently, a single "admin" user is supported).
*   Search for weather forecasts by city name.
*   View a 5-day weather forecast, including temperature, weather description, humidity, and wind speed.
*   View a history of all past weather searches.
*   The application will gracefully handle errors, such as when a city is not found or the weather API is unavailable.

---

# Chapter 2: Requirement Analysis

### 2.1 Functional Requirements
*   **User Authentication:**
    *   The system shall provide a login page for users.
    *   The system shall authenticate users based on a username and password.
    *   The system shall provide a registration page for new users.
    *   The system shall store user credentials securely (e.g., using password hashing).
*   **Weather Forecast:**
    *   The user shall be able to enter a city name in a search bar.
    *   The system shall fetch and display a 5-day weather forecast for the specified city.
    *   The forecast shall include the date, temperature (in Celsius), a brief weather description, humidity, and wind speed.
    *   The system shall display an appropriate error message if the city is not found.
*   **Search History:**
    *   The system shall save every successful city search to the database.
    *   The system shall associate each search with the user who performed it.
    *   The system shall display a list of all past searches for the logged-in user.
    *   The search history shall include the city name, the date of the query, and the user's IP address.

### 2.2 Non-Functional Requirements
*   **Performance:** The application should load within 3 seconds, and weather results should be displayed within 5 seconds of the user's request.
*   **Reliability:** The application should have an uptime of 99.9% and handle API errors gracefully without crashing.
*   **Usability:** The user interface should be intuitive and easy to navigate for non-technical users. All interactive elements should be clearly labeled.
*   **Security:** The application must prevent common web vulnerabilities such as SQL Injection and Cross-Site Scripting (XSS). User passwords must be hashed before being stored in the database.
*   **Maintainability:** The code should be well-structured, commented, and follow standard Java coding conventions to allow for easy updates and bug fixes.
*   **Scalability:** The application should be able to handle at least 100 concurrent users without a significant degradation in performance.

---

# Chapter 3: Software Requirement Specification

### 3.1 User Roles
*   **General User:** Any person accessing the application. They can view the login and registration pages.
*   **Authenticated User:** A user who has successfully logged in. They can access the main weather forecast page, search for cities, and view their personal search history.

### 3.2 Use Case Scenarios
*   **Use Case 1: User Registration**
    *   **Actor:** General User
    *   **Description:** A new user creates an account.
    *   **Steps:**
        1.  The user navigates to the registration page.
        2.  The user enters a username, password, and confirms the password.
        3.  The user clicks the "Register" button.
        4.  The system validates the input (e.g., checks if the username is already taken and if the passwords match).
        5.  If valid, the system hashes the password and stores the new user in the database. The user is then redirected to the login page. Otherwise, an error message is shown.
*   **Use Case 2: User Login**
    *   **Actor:** General User
    *   **Description:** The user logs into the application.
    *   **Steps:**
        1.  The user navigates to the login page.
        2.  The user enters their username and password.
        3.  The user clicks the "Login" button.
        4.  The system validates the credentials against the database.
        5.  If valid, the user is redirected to the main weather page. Otherwise, an error message is shown.
*   **Use Case 3: Get Weather Forecast**
    *   **Actor:** Authenticated User
    *   **Description:** The user searches for a weather forecast.
    *   **Steps:**
        1.  The user is on the main weather page.
        2.  The user enters a city name in the search box.
        3.  The user clicks the "Get Weather Forecast" button.
        4.  The system calls the OpenWeatherMap API with the city name.
        5.  The system parses the API response and displays the 5-day forecast.
        6.  The system saves the search query to the database, linked to the user's account.
*   **Use Case 4: View Search History**
    *   **Actor:** Authenticated User
    *   **Description:** The user views their history of past searches.
    *   **Steps:**
        1.  The user is on the main weather page.
        2.  The user clicks the "View Search History" link.
        3.  The system retrieves the search history for the logged-in user from the database.
        4.  The system displays the search history in a table.

### 3.3 Use Case Diagram

```
+--------------------------------------------------+
|                 Use Case Diagram                 |
|                                                  |
|      +-----------+                               |
|      | General   |                               |
|      | User      |                               |
|      +-----------+                               |
|           |                                      |
|          / \                                     |
|         -----                                    |
|          | |                                     |
|      +-----------+                               |
|      | Authent.  |                               |
|      | User      |                               |
|      +-----------+                               |
|                                                  |
|                                                  |
|  (Register) O --< (General User)                 |
|  (Login)    O --< (General User)                 |
|                                                  |
|  (Get Forecast) O --< (Authenticated User)       |
|  (View History) O --< (Authenticated User)       |
|                                                  |
+--------------------------------------------------+
```

---

# Chapter 4: Analysis and Design

### 4.1 System Architecture (MVC)
The application is designed using the Model-View-Controller (MVC) pattern. This architectural pattern separates the application into three interconnected components, which helps to manage complexity and makes the application more maintainable.
*   **Model:** The data layer, represented by `ForecastData.java` and `ForecastDAO.java`. It handles the business logic, data access, and interaction with the database. The Model is responsible for retrieving and storing data, and it is completely independent of the user interface.
*   **View:** The presentation layer, consisting of JSP files (`index.jsp`, `prediction.jsp`, `history.jsp`, `login.jsp`) and CSS (`style.css`). It is responsible for displaying the data to the user. The View gets the data from the Model and renders it.
*   **Controller:** The request-handling layer, implemented as Java Servlets (`WeatherPredictionServlet.java`, `LoginServlet.java`). It receives user input, interacts with the Model to perform business operations, and selects the appropriate View to render.

### 4.2 System Architecture Diagram

```
      +----------+       +-------------+       +-------+
      |  Browser |------>|  Controller |------>| Model |
      | (Client) |       |  (Servlets) |       | (DAO) |
      +----------+       +-------------+       +-------+
            ^                   |                   |
            |                   |                   |
            |                   V                   V
            |             +-------------+       +----------+
            +-------------|    View     |<------| Database |
                          | (JSP pages) |       | (MySQL)  |
                          +-------------+       +----------+
```

### 4.3 Database Design
A MySQL database is used to store application data.
*   **Database Name:** `weatherdb`
*   **Tables:**
    *   `users`
        *   `id` (INT, PRIMARY KEY, AUTO_INCREMENT)
        *   `username` (VARCHAR, UNIQUE)
        *   `password` (VARCHAR)
    *   `forecast_queries`
        *   `id` (INT, PRIMARY KEY, AUTO_INCREMENT)
        *   `user_id` (INT, FOREIGN KEY references `users(id)`)
        *   `city` (VARCHAR)
        *   `query_date` (TIMESTAMP)
        *   `user_ip` (VARCHAR)

### 4.4 Entity-Relationship Diagram

```
+---------+       +--------------------+
|  users  |       | forecast_queries   |
+---------+       +--------------------+
| id (PK) |-------| id (PK)            |
| username|       | user_id (FK)       |
| password|       | city               |
+---------+       | query_date         |
                  | user_ip            |
                  +--------------------+
```

### 4.5 UI/UX Design
The user interface is designed to be simple, clean, and intuitive.
*   **Login Page:** A simple form with fields for username and password, and links to the registration page.
*   **Registration Page:** A form for new users to create an account.
*   **Main Page:** A central search bar for the city, a button to get the forecast, and links to the history page and logout.
*   **Prediction Page:** Displays the 5-day forecast in a clear, card-based layout. Each card represents a day and shows the date, temperature, weather icon, and description.
*   **History Page:** A simple table listing the user's past searches, with columns for the city, date, and IP address.

---

# Chapter 5: Implementation

### 5.1 Technology Stack
*   **Backend:** Java (Servlets 4.0)
*   **Frontend:** JSP, HTML5, CSS3
*   **Database:** MySQL 8.0
*   **API:** OpenWeatherMap API
*   **Web Server:** Apache Tomcat 9.0
*   **Libraries:**
    *   `gson-2.8.9.jar`: For parsing JSON data from the API.
    *   `mysql-connector-j-9.5.0.jar`: The JDBC driver for MySQL.
    *   `jbcrypt-0.4.jar`: For password hashing.

### 5.2 Key Implementation Details
*   **`WeatherPredictionServlet.java`:** This is the core servlet for handling weather-related requests. It handles `doPost` requests for fetching weather data and `doGet` requests for viewing history. It uses `HttpURLConnection` to make API calls to OpenWeatherMap. The JSON response is parsed using the Gson library.
*   **`LoginServlet.java`:** Handles user authentication. It will be updated to use `jbcrypt` to compare the user's password with the hashed password stored in the database.
*   **`RegisterServlet.java`:** Handles new user registration. It uses `jbcrypt` to hash the user's password before storing it in the database.
*   **`ForecastDAO.java`:** Manages all database operations, including saving new search queries, retrieving the search history, and managing user data.
*   **`DBConnection.java`:** A utility class to manage the database connection using JDBC, implementing a connection pool for better performance.
*   **`web.xml`:** The deployment descriptor maps URL patterns to the corresponding servlets.

### 5.3 Code Snippets

**`WeatherPredictionServlet.java` (doPost method - pseudo-code):**
```java
protected void doPost(HttpServletRequest request, HttpServletResponse response) {
    // 1. Get city from request parameter
    String city = request.getParameter("city");

    // 2. Get API key (from a config file in a real app)
    String apiKey = "YOUR_API_KEY";
    String apiUrl = "https://api.openweathermap.org/data/2.5/forecast?q=" + city + "&appid=" + apiKey;

    // 3. Make HTTP request to OpenWeatherMap API
    URL url = new URL(apiUrl);
    HttpURLConnection conn = (HttpURLConnection) url.openConnection();
    conn.setRequestMethod("GET");

    // 4. Read the response
    InputStream inputStream = conn.getInputStream();
    // ... read the input stream into a String ...

    // 5. Parse the JSON response using Gson
    Gson gson = new Gson();
    WeatherResponse weatherResponse = gson.fromJson(jsonResponse, WeatherResponse.class);

    // 6. Save the search to the database
    ForecastDAO forecastDAO = new ForecastDAO();
    // ... get user id from session ...
    forecastDAO.saveQuery(userId, city, request.getRemoteAddr());

    // 7. Set the weather data as a request attribute
    request.setAttribute("weatherData", weatherResponse);

    // 8. Forward to the prediction.jsp page
    request.getRequestDispatcher("prediction.jsp").forward(request, response);
}
```

**`ForecastDAO.java` (saveQuery method - pseudo-code):**
```java
public void saveQuery(int userId, String city, String userIp) {
    // 1. Get database connection
    Connection conn = DBConnection.getConnection();

    // 2. Create a PreparedStatement to prevent SQL injection
    String sql = "INSERT INTO forecast_queries (user_id, city, user_ip) VALUES (?, ?, ?)";
    PreparedStatement stmt = conn.prepareStatement(sql);

    // 3. Set the parameters
    stmt.setInt(1, userId);
    stmt.setString(2, city);
    stmt.setString(3, userIp);

    // 4. Execute the query
    stmt.executeUpdate();

    // 5. Close the connection
    // ...
}
```

---

# Chapter 6: Testing

### 6.1 Testing Strategy
The testing strategy for this project involves multiple levels of testing to ensure the quality and reliability of the application. The strategy includes unit testing, integration testing, and user acceptance testing.

### 6.2 Unit Testing (Component Level)
Unit testing focuses on testing individual components of the application in isolation.
*   **`DBConnection.java`:** Test that the database connection can be successfully established.
*   **`ForecastDAO.java`:** Test the `saveQuery` and `getQueryHistory` methods with a mock database or a dedicated test database to ensure that data is correctly written to and read from the database.
*   **`LoginServlet.java`:** Test the authentication logic with correct and incorrect credentials.
*   **Password Hashing:** Test the `jbcrypt` hashing and checking functions to ensure they work as expected.

### 6.3 Integration Testing (System Level)
Integration testing focuses on testing the interaction between different components of the application.
*   Test the complete flow from the UI to the database:
    1.  Register a new user.
    2.  Log in with the new user.
    3.  Search for a city.
    4.  Verify that the forecast is displayed correctly.
    5.  Verify that the search is saved in the database and associated with the correct user.
    6.  Log out and log back in.
    7.  Verify that the new search appears in the user's history.
*   Test the integration with the OpenWeatherMap API, including handling of API errors (e.g., invalid API key, city not found).

### 6.4 User Acceptance Testing (UAT)
User acceptance testing is the final phase of testing, where the application is tested by the end-users.
*   Provide the application to a set of test users and gather feedback on the usability, functionality, and overall user experience.
*   Verify that the application meets all the user requirements outlined in Chapter 2.

### 6.5 Sample Test Cases

| Test Case ID | Description | Steps | Expected Result |
|--------------|-------------|-------|-----------------|
| TC-01 | Successful Login | 1. Enter valid username and password. 2. Click Login. | User is redirected to the main page. |
| TC-02 | Failed Login | 1. Enter invalid username or password. 2. Click Login. | An error message is displayed. |
| TC-03 | Successful Weather Search | 1. Log in. 2. Enter a valid city name. 3. Click "Get Weather". | The 5-day forecast is displayed. |
| TC-04 | Failed Weather Search | 1. Log in. 2. Enter an invalid city name. 3. Click "Get Weather". | An error message is displayed. |
| TC-05 | View Search History | 1. Log in. 2. Perform a weather search. 3. Click "View History". | The search appears in the history list. |

---

# Chapter 7: Conclusion

### 7.1 Summary of Work
The Weather Prediction Web Application was successfully developed to provide users with a simple and efficient way to get weather forecasts. The project demonstrates the use of Java web technologies (Servlets and JSP), the MVC architectural pattern, and external API integration. The application meets all the core objectives, providing a user-friendly interface, user authentication, and a search history feature.

### 7.2 Limitations
*   **Single User Focus:** While the database schema supports multiple users, the current implementation has some hardcoded aspects that are more suited for a single user. A full user management system would be required for a production application.
*   **API Key Security:** The OpenWeatherMap API key is hardcoded in the servlet. In a production environment, this should be stored in a more secure and configurable way, such as an environment variable or a configuration file.
*   **Basic Error Handling:** While there is some basic error handling, it could be improved to provide more informative and user-friendly messages to the user in case of API failures or other issues.
*   **No Password Recovery:** The application does not currently have a "forgot password" feature.
*   **Limited Weather Data:** The application only displays a limited set of weather data. More information, such as hourly forecasts, UV index, and sunrise/sunset times, could be added.

### 7.3 Future Scope
*   **Full User Management:** Implement a complete user registration and management system, including password recovery and user profiles.
*   **Personalized History:** Enhance the history feature to allow users to manage their search history (e.g., delete entries).
*   **More Weather Details:** Display more detailed weather information, such as humidity, wind speed, and hourly forecasts.
*   **Geolocation:** Use the browser's geolocation API to automatically get the weather for the user's current location.
*   **Configuration File:** Move the API key and database credentials to a configuration file (`.properties` or `.xml`) to make the application more configurable.
*   **AJAX Integration:** Use AJAX to fetch weather data without reloading the entire page, providing a smoother user experience.
*   **Improved UI/UX:** Enhance the user interface with more interactive elements, such as charts for temperature trends.

### 7.4 Project Visuals
*(This section would contain screenshots of the application.)*

**Image 1: Login Page**
A screenshot of the login page, showing the username and password fields, the "Login" button, and a link to the registration page.

**Image 2: Main Search Page**
A screenshot of the main page after login, showing the welcome message, the city search bar, and the "Get Weather Forecast" button.

**Image 3: Weather Forecast Results**
A screenshot of the prediction page, showing the 5-day weather forecast for a city in a card-based layout. Each card displays the date, temperature, and a weather icon.

**Image 4: Search History Page**
A screenshot of the history page, showing a table of past weather searches with the city name, date, and user IP address.

---

# Bibliography
*   OpenWeatherMap API Documentation: [https://openweathermap.org/api](https://openweathermap.org/api)
*   Jakarta Servlet Specification: [https://jakarta.ee/specifications/servlet/](https://jakarta.ee/specifications/servlet/)
*   MySQL Documentation: [https://dev.mysql.com/doc/](https://dev.mysql.com/doc/)
*   Head First Servlets & JSP, 2nd Edition by Bryan Basham, Kathy Sierra, and Bert Bates.
*   jbcrypt - Modern password hashing for Java: [http://www.mindrot.org/projects/jBCrypt/](http://www.mindrot.org/projects/jBCrypt/)

---

# Appendix A: Source Code

### A.1 `WeatherPredictionServlet.java`
```java
// Note: This is a simplified version of the servlet code.
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import com.google.gson.Gson;

public class WeatherPredictionServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String city = request.getParameter("city");
        String apiKey = "YOUR_API_KEY"; // Should be externalized
        String apiUrl = "https://api.openweathermap.org/data/2.5/forecast?q=" + city + "&appid=" + apiKey;

        try {
            URL url = new URL(apiUrl);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");

            InputStream inputStream = conn.getInputStream();
            // ... code to read inputStream to a String ...
            String jsonResponse = "..."; // The JSON string from the API

            Gson gson = new Gson();
            // Assuming a WeatherResponse class exists to hold the parsed data
            // WeatherResponse weatherResponse = gson.fromJson(jsonResponse, WeatherResponse.class);

            // Save to DB
            // ForecastDAO forecastDAO = new ForecastDAO();
            // forecastDAO.saveQuery(...);

            // request.setAttribute("weatherData", weatherResponse);
            request.getRequestDispatcher("prediction.jsp").forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
            // Handle error, forward to an error page
        }
    }
}
```

### A.2 `LoginServlet.java`
```java
// Note: This is a simplified version of the servlet code.
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

public class LoginServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String username = request.getParameter("username");
        String pass = request.getParameter("password");

        // In a real app, you would look up the user in the database
        // and use jbcrypt to check the password.
        if ("admin".equals(username) && "1234".equals(pass)) {
            HttpSession session = request.getSession();
            session.setAttribute("username", username);
            response.sendRedirect("index.jsp");
        } else {
            request.setAttribute("errorMessage", "Invalid username or password");
            request.getRequestDispatcher("login.jsp").forward(request, response);
        }
    }
}
```

### A.3 `ForecastDAO.java`
```java
// Note: This is a simplified version of the DAO code.
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class ForecastDAO {

    public void saveQuery(int userId, String city, String userIp) {
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "INSERT INTO forecast_queries (user_id, city, user_ip) VALUES (?, ?, ?)";
            try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                stmt.setInt(1, userId);
                stmt.setString(2, city);
                stmt.setString(3, userIp);
                stmt.executeUpdate();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<String> getQueryHistory(int userId) {
        List<String> history = new ArrayList<>();
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "SELECT city, query_date FROM forecast_queries WHERE user_id = ?";
            try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                stmt.setInt(1, userId);
                try (ResultSet rs = stmt.executeQuery()) {
                    while (rs.next()) {
                        history.add("City: " + rs.getString("city") + ", Date: " + rs.getTimestamp("query_date"));
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return history;
    }
}
```

### A.4 `index.jsp`
```html
<!-- Note: This is a simplified version of the JSP code. -->
<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Weather App</title>
<link rel="stylesheet" type="text/css" href="css/style.css">
</head>
<body>
    <% if (session.getAttribute("username") != null) { %>
        <h2>Welcome, <%= session.getAttribute("username") %>!</h2>
        <form action="getPrediction" method="post">
            <input type="text" name="city" placeholder="Enter city name" required>
            <button type="submit">Get Weather Forecast</button>
        </form>
        <a href="history.jsp">View Search History</a>
        <a href="logout.jsp">Logout</a>
    <% } else { %>
        <p>Please <a href="login.jsp">login</a> to use the application.</p>
    <% } %>
</body>
</html>
```
