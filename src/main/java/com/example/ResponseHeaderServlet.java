package com.example;

import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/headers")
public class ResponseHeaderServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Example 1: Set MIME type
        response.setContentType("text/plain");

        // Example 2: Add custom headers
        response.setHeader("Author", "Suraj");
        response.setHeader("Lab", "Response Header Example");

        PrintWriter out = response.getWriter();
        out.println("This is plain text output.");
        out.println("MIME Type: text/plain");
        out.println("Custom Headers added to the response.");
    }
}
