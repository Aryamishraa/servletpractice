
package com.demo;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebListener;
import jakarta.servlet.http.*;

import java.util.Date;
import java.util.concurrent.atomic.AtomicInteger;

@WebListener
public class AppListener implements ServletContextListener,
                                   HttpSessionListener {

    private static final AtomicInteger activeUsers =
            new AtomicInteger();

    @Override
    public void contextInitialized(ServletContextEvent e) {

        ServletContext context = e.getServletContext();

        // Initialize application data
        context.setAttribute("appStarted", new Date());

        // Initially, no active sessions
        context.setAttribute("activeUsers", 0);

        System.out.println("Application started");
    }

    @Override
    public void contextDestroyed(ServletContextEvent e) {
        System.out.println("Application stopped");
    }

    @Override
    public void sessionCreated(HttpSessionEvent e) {

        int n = activeUsers.incrementAndGet();

        e.getSession().getServletContext()
                .setAttribute("activeUsers", n);

        System.out.println("Active sessions: " + n);
    }

    @Override
    public void sessionDestroyed(HttpSessionEvent e) {

        int n = activeUsers.decrementAndGet();

        e.getSession().getServletContext()
                .setAttribute("activeUsers", n);

        System.out.println("Active sessions: " + n);
    }
}

