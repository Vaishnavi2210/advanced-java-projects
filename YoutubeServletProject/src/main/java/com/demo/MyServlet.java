package com.demo;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;


public class MyServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        // 1️⃣ Set content type
       resp.setContentType("Text/Html");
        // 2️⃣ Get writer
       PrintWriter out = resp.getWriter();

        // 3️⃣ Send HTML to browser
        out.println("<h2>Hello from MyServlet!</h2>");
        out.println("<p>This doGet working now 😄</p>");

    }
}
