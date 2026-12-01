package com.demo.dayy2;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/header")
public class HeaderServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws IOException {

        response.setContentType("text/html;charset=UTF-8");

        HttpSession session = request.getSession(false);

        String username = "Guest";

        if (session != null && session.getAttribute("user") != null) {
            username = session.getAttribute("user").toString();
        }

        String context = request.getContextPath();

        String home = response.encodeURL(context + "/");
        String catalog = response.encodeURL(context + "/catalog");
        String cart = response.encodeURL(context + "/cart");
        String logout = response.encodeURL(context + "/logout");

        response.getWriter().println(
            "<div style='background:#eeeeee;padding:15px;'>"
        );

        response.getWriter().println("<h2>Online Book Store</h2>");

        response.getWriter().println(
            "<p>Welcome, " + escapeHtml(username) + "</p>"
        );

        response.getWriter().println(
            "<a href='" + home + "'>Home</a> | "
        );

        response.getWriter().println(
            "<a href='" + catalog + "'>Catalogue</a> | "
        );

        response.getWriter().println(
            "<a href='" + cart + "'>Cart</a> | "
        );

        response.getWriter().println(
            "<a href='" + logout + "'>Logout</a>"
        );

        response.getWriter().println("</div><hr>");
    }

    private String escapeHtml(String value) {
        return value.replace("&", "&amp;")
                    .replace("<", "&lt;")
                    .replace(">", "&gt;")
                    .replace("\"", "&quot;")
                    .replace("'", "&#39;");
    }
}
