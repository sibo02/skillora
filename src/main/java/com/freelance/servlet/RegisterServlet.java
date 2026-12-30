package com.freelance.servlet;

import com.freelance.Db;
import com.freelance.Password;
import java.io.IOException;
import java.sql.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        request.setCharacterEncoding("UTF-8");
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String role = "client".equals(request.getParameter("role")) ? "client" : "freelancer";
        String message = "Account created";

        String sql = "INSERT INTO users (name, email, password_hash, role) VALUES (?, ?, ?, ?)";
        try (Connection db = Db.connect(); PreparedStatement query = db.prepareStatement(sql)) {
            query.setString(1, name);
            query.setString(2, email);
            query.setString(3, Password.hash(password));
            query.setString(4, role);
            query.executeUpdate();
        } catch (SQLIntegrityConstraintViolationException e) {
            message = "That email is already registered";
        } catch (Exception e) {
            log("Register failed", e);
            message = "Something went wrong";
        }

        response.setContentType("text/html;charset=UTF-8");
        response.getWriter().println("<link rel='stylesheet' href='css/style.css'><section><h1>"
            + message + "</h1><a class='button' href='login.html'>Log in</a></section>");
    }
}