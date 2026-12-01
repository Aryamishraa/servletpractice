package com.demo.dayy2;

import java.io.IOException;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebInitParam;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(
    urlPatterns = "/catalog",
    loadOnStartup = 1,
    initParams = {
        @WebInitParam(name = "currency", value = "Rs.")
    }
)
public class CatalogServlet extends HttpServlet {

    private String currency;

    @Override
    public void init() throws ServletException {
        currency = getServletConfig().getInitParameter("currency");
        System.out.println("CatalogServlet Initialized");
    }

    @Override
@SuppressWarnings("unchecked")
protected void doGet(HttpServletRequest request,
                     HttpServletResponse response)
        throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");

        Map<Integer, Book> catalogue =
            (Map<Integer, Book>) getServletContext().getAttribute("catalogue");

        AtomicInteger visits =
            (AtomicInteger) getServletContext().getAttribute("visitCount");

        if (catalogue == null || visits == null) {
            response.sendError(500, "Catalogue is not available");
            return;
        }

        int visitCount = visits.incrementAndGet();

        RequestDispatcher header =
            request.getRequestDispatcher("/header");

        header.include(request, response);

        response.getWriter().println("<h2>Available Books</h2>");
        response.getWriter().println("<p>Catalogue Visits: " + visitCount + "</p>");

        response.getWriter().println("<table border='1' cellpadding='10'>");
        response.getWriter().println(
            "<tr><th>ID</th><th>Title</th><th>Author</th><th>Price</th><th>Action</th></tr>"
        );

        for (Book book : catalogue.values()) {

            String addURL = response.encodeURL(
                request.getContextPath() + "/cart?action=add&id=" + book.getId()
            );

            response.getWriter().println("<tr>");
            response.getWriter().println("<td>" + book.getId() + "</td>");
            response.getWriter().println("<td>" + escapeHtml(book.getTitle()) + "</td>");
            response.getWriter().println("<td>" + escapeHtml(book.getAuthor()) + "</td>");
            response.getWriter().println("<td>" + currency + " " + book.getPrice() + "</td>");
            response.getWriter().println("<td><a href='" + addURL + "'>Add to Cart</a></td>");
            response.getWriter().println("</tr>");
        }

        response.getWriter().println("</table>");
    }

    @Override
    public void destroy() {
        System.out.println("CatalogServlet Destroyed");
    }

    private String escapeHtml(String value) {
        return value.replace("&", "&amp;")
                    .replace("<", "&lt;")
                    .replace(">", "&gt;")
                    .replace("\"", "&quot;")
                    .replace("'", "&#39;");
    }
}
