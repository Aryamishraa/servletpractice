package com.demo;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req,
                         HttpServletResponse resp)
            throws ServletException, IOException {

        req.setCharacterEncoding("UTF-8");
        resp.setContentType("text/html");

        String name = req.getParameter("name");
        String gender = req.getParameter("gender");
        String[] skills = req.getParameterValues("skill");
        String city = req.getParameter("city");

        PrintWriter out = resp.getWriter();

        out.println("<html><body>");
        out.println("<h2>Registration Successful</h2>");

        out.println("<p>Name: " + name + "</p>");
        out.println("<p>Gender: " + gender + "</p>");

        out.println("<p>Skills: ");

        if (skills != null) {
            for (String skill : skills) {
                out.println(skill + " ");
            }
        }

        out.println("</p>");
        out.println("<p>City: " + city + "</p>");

        out.println("</body></html>");
    }
}
