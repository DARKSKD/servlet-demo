package com.example;

import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/readForm")
public class ReadFormServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String name = request.getParameter("username");
        String[] hobbies = request.getParameterValues("hobbies");

        out.println("<html><body>");
        out.println("<h2>Welcome, " + name + "!</h2>");
        out.println("<p>Your selected hobbies:</p>");
        if (hobbies != null) {
            out.println("<ul>");
            for (String h : hobbies) {
                out.println("<li>" + h + "</li>");
            }
            out.println("</ul>");
        } else {
            out.println("<p>No hobbies selected.</p>");
        }
        out.println("</body></html>");
    }
}
