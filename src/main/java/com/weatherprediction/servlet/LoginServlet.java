package com.weatherprediction.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        // ✅ Simple static authentication (can later connect to DB)
        if ("admin".equals(username) && "1234".equals(password)) {

            // Create session and store user
            HttpSession session = request.getSession();
            session.setAttribute("username", username);

            // ✅ Redirect directly to your weather home page (index.jsp)
            response.sendRedirect(request.getContextPath() + "/index.jsp");

        } else {
            // ❌ Invalid login → return to login.jsp with error message
            request.setAttribute("errorMessage", "Invalid username or password!");
            request.getRequestDispatcher("login.jsp").forward(request, response);
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Redirect GET requests to login page
        response.sendRedirect(request.getContextPath() + "/login.jsp");
    }
}
