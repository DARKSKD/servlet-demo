package com.example;

import java.io.*;
import java.time.LocalTime;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/dynamic")
public class DynamicContentServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        String username = request.getParameter("username");
        String color = request.getParameter("color");

        if (username == null || username.isBlank()) username = "Guest";
        if (color == null || color.isBlank()) color = "blue";

        LocalTime time = LocalTime.now();
        String greeting;
        if (time.isBefore(LocalTime.NOON)) {
            greeting = "Good Morning";
        } else if (time.isBefore(LocalTime.of(17, 0))) {
            greeting = "Good Afternoon";
        } else {
            greeting = "Good Evening";
        }

        out.println("<html><body style='background-color:" + color.toLowerCase() + "; color:white; text-align:center;'>");
        out.println("<h2>" + greeting + ", " + username + "!</h2>");
        out.println("<p>The background color is dynamically set to your choice: <b>" + color + "</b></p>");
        out.println("<p>Current Server Time: " + time + "</p>");
        out.println("</body></html>");
    }
}

