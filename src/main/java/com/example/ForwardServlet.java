package com.example;

import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/forwardDemo")
public class ForwardServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("username");
        request.setAttribute("user", name);

        RequestDispatcher rd = request.getRequestDispatcher("welcome");
        rd.forward(request, response);
    }
}
