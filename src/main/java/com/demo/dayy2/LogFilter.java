package com.demo.dayy2;

import java.io.IOException;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;

@WebFilter("/*")
public class LogFilter implements Filter {

    @Override
    public void doFilter(ServletRequest req,
                         ServletResponse resp,
                         FilterChain chain)
                         throws IOException, ServletException {

        HttpServletRequest r = (HttpServletRequest) req;

        long start = System.currentTimeMillis();

        System.out.println("Request: " + r.getMethod()
                           + " " + r.getRequestURI());

        chain.doFilter(req, resp);

        System.out.println("Took "
                           + (System.currentTimeMillis() - start)
                           + " ms");
    }
}
