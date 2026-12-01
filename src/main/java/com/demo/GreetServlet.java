package com.demo;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.annotation.WebInitParam;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(
    urlPatterns = "/greet",
    initParams = @WebInitParam(
        name = "greeting",
        value = "Welcome"
    )
)
public class GreetServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req,
                         HttpServletResponse resp)
            throws ServletException, IOException {

        String g = getServletConfig()
                .getInitParameter("greeting");

        resp.setContentType("text/plain");
        resp.getWriter().println(g + "!");
    }
}


