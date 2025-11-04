package com.example;

import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/redirectExample")
public class RedirectServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String site = request.getParameter("site");

        if ("google".equalsIgnoreCase(site)) {
            response.sendRedirect("https://www.google.com");
        } else if ("youtube".equalsIgnoreCase(site)) {
            response.sendRedirect("https://www.youtube.com");
        } else {
            response.sendRedirect("https://www.github.com");
        }
    }
}
