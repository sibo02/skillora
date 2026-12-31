package com.freelance.servlet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.freelance.Db;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/jobs")
public class JobServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        request.setCharacterEncoding("UTF-8");
        String sql = "INSERT INTO jobs (category,title,description,budget) VALUES (?,?,?,?)";

        try (Connection db = Db.connect(); PreparedStatement query = db.prepareStatement(sql)) {
            query.setString(1, request.getParameter("category"));
            query.setString(2, request.getParameter("title"));
            query.setString(3, request.getParameter("description"));
            query.setInt(4, Integer.parseInt(request.getParameter("budget")));
            query.executeUpdate();
            response.sendRedirect("jobs.html");
        } catch (Exception e) {
            log("Post job failed", e);
            response.sendError(500, "Could not save the job");
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        response.setContentType("text/html;charset=UTF-8");
        String sql = "SELECT id,category, title, description, budget FROM jobs ORDER BY id DESC";

        try (Connection db = Db.connect(); PreparedStatement query = db.prepareStatement(sql)) {
            ResultSet row = query.executeQuery();
            while (row.next()) {
               response.getWriter().println("<div class='work p'>"
                + "<small>" + clean(row.getString("category")) + "</small>"
                + "<h3>" + clean(row.getString("title")) + "</h3>"
                + "<p>" + clean(row.getString("description")) + "</p>"
                + "<b>" + row.getInt("budget") + " ETB</b>"
                + "<form class='apply' action='apply' method='post'>"
                + "<input type='hidden' name='jobId' value='" + row.getInt("id") + "'>"
                + "<textarea name='message' rows='3' placeholder='Why are you a good fit?' required></textarea>"
                + "<button class='button'>Apply</button></form></div>");
            }
        } catch (Exception e) {
            log("Load jobs failed", e);
        }
    }

    private String clean(String text) {
        return text.replace("&", "&amp;").replace("<", "&lt;");
    }
}