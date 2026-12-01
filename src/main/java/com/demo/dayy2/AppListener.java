package com.demo.dayy2;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;
import jakarta.servlet.http.HttpSessionEvent;
import jakarta.servlet.http.HttpSessionListener;

import java.util.Date;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

@WebListener
public class AppListener implements ServletContextListener, HttpSessionListener {

    @Override
    public void contextInitialized(ServletContextEvent event) {

        ServletContext context = event.getServletContext();

        // Read store name from web.xml
        String storeName = context.getInitParameter("storeName");

        if (storeName == null) {
            storeName = "Online Book Store";
        }

        context.setAttribute("storeName", storeName);

        // Create shared book catalogue
        Map<Integer, Book> catalogue = new LinkedHashMap<>();

        catalogue.put(1, new Book(1, "Head First Java", "Kathy Sierra", 650));
        catalogue.put(2, new Book(2, "Effective Java", "Joshua Bloch", 720));
        catalogue.put(3, new Book(3, "Clean Code", "Robert Martin", 590));

        context.setAttribute("catalogue", catalogue);

        // Initialize counters
        context.setAttribute("activeUsers", new AtomicInteger(0));
        context.setAttribute("visitCount", new AtomicInteger(0));

        context.setAttribute("appStarted", new Date());

        System.out.println(storeName + " started successfully!");
    }

    @Override
    public void contextDestroyed(ServletContextEvent event) {
        System.out.println("Online Book Store stopped!");
    }

    @Override
    public void sessionCreated(HttpSessionEvent event) {

        ServletContext context =
            event.getSession().getServletContext();

        AtomicInteger activeUsers =
            (AtomicInteger) context.getAttribute("activeUsers");

        if (activeUsers != null) {
            int count = activeUsers.incrementAndGet();
            System.out.println("Active sessions: " + count);
        }
    }

    @Override
    public void sessionDestroyed(HttpSessionEvent event) {

        ServletContext context =
            event.getSession().getServletContext();

        AtomicInteger activeUsers =
            (AtomicInteger) context.getAttribute("activeUsers");

        if (activeUsers != null) {
            int count = activeUsers.decrementAndGet();
            System.out.println("Active sessions: " + count);
        }
    }
}
