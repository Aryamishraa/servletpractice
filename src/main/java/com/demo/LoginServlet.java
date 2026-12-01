package com.demo;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req,
                         HttpServletResponse resp)
            throws ServletException, IOException {

        String user = req.getParameter("username");
        String pass = req.getParameter("password");

        if ("admin".equals(user) && "1234".equals(pass)) {

            req.setAttribute("name", user);

            req.getRequestDispatcher("/welcome")
               .forward(req, resp);

        } else {

            req.setAttribute("error",
                    "Invalid username or password");

            req.getRequestDispatcher("/login.jsp")
               .forward(req, resp);
        }
    }
}
