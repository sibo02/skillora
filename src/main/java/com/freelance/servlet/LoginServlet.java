package com.freelance.servlet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.freelance.Db;
import com.freelance.Password;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        String message = "Wrong email or password";

        String sql = "SELECT name, role, password_hash FROM users WHERE email = ?";
        try (Connection db = Db.connect(); PreparedStatement query = db.prepareStatement(sql)) {
            query.setString(1, request.getParameter("email"));
            ResultSet row = query.executeQuery();
            if (row.next() && Password.matches(request.getParameter("password"), row.getString("password_hash"))) {
                request.getSession().setAttribute("name", row.getString("name"));
                request.getSession().setAttribute("role", row.getString("role"));
                response.sendRedirect("dashboard");
                return;
            }
        } catch (Exception e) {
            log("Login failed", e);
            message = "Something went wrong";
        }

        response.setContentType("text/html;charset=UTF-8");
        response.getWriter().println("<link rel='stylesheet' href='css/style.css'><section><h1>"
            + message + "</h1><a class='button' href='login.html'>Try again</a></section>");
    }
}