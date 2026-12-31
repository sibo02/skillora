package com.freelance.servlet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

import com.freelance.Db;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/apply")
public class ProposalServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        request.setCharacterEncoding("UTF-8");
        HttpSession session = request.getSession(false);
        if (session == null || !"freelancer".equals(session.getAttribute("role"))
                || session.getAttribute("email") == null) {
            response.sendRedirect("login.html");
            return;
        }

        String sql = "INSERT INTO  proposals (job_id, freelancer_email,message) VALUES (?,?,?)";
        try (Connection db = Db.connect(); PreparedStatement query = db.prepareStatement(sql)) {
            query.setInt(1, Integer.parseInt(request.getParameter("jobId")));
            query.setString(2, (String) session.getAttribute("email"));
            query.setString(3, request.getParameter("message"));
            query.executeUpdate();
            response.sendRedirect("dashboard");
        } catch (Exception e) {
            log("Proposal failed", e);
            response.sendError(500, "Could not send the proposal");
        }
    }
}