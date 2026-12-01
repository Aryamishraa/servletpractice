package com.demo;

import java.io.IOException;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/context")
public class ContextServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req,
                         HttpServletResponse resp)
            throws ServletException, IOException {

        ServletContext ctx = getServletContext();

        String app = ctx.getInitParameter("appName");

        resp.setContentType("text/plain");
        resp.setCharacterEncoding("UTF-8");

        resp.getWriter().println("Application: " + app);
        resp.getWriter().println("Server: " + ctx.getServerInfo());
        resp.getWriter().println("Real path: " + ctx.getRealPath("/"));

        ctx.log("ContextServlet was called");
    }
}
