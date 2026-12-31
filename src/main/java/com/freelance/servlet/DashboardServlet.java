package com.freelance.servlet;

import java.io.IOException;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/dashboard")
public class DashboardServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("name") == null) {
            response.sendRedirect("login.html");
            return;
        }
        String name = session.getAttribute("name").toString().replace("&", "&amp;").replace("<", "&lt;");

        String cards = "client".equals(session.getAttribute("role"))
            ? card("post-job.html", "Post a job", "Describe your work and set a budget.")
              + card("clients.html", "Plan your job", "Check your goal and deadline.")
            : card("jobs.html", "Browse jobs", "Find work that matches your skills.")
              + card("about.html", "How it works", "Learn the steps to get started.");

        response.setContentType("text/html;charset=UTF-8");
        response.getWriter().println("<!DOCTYPE html><html><head><meta name='viewport' content='width=device-width, initial-scale=1'>"
            + "<title>Dashboard | Skillora</title><link rel='stylesheet' href='css/style.css'></head><body><nav></nav>"
            + "<section><h1>Welcome, " + name + "!</h1><div class='grid'>" + cards + "</div></section>"
            + "<script src='js/theme.js'></script></body></html>");
    }

    private String card(String link, String title, String text) {
        return "<a class='card' href='" + link + "'><h3>" + title + "</h3><p>" + text + "</p></a>";
    }
}
