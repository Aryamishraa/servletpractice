
package com.demo.dayy2;

import java.io.IOException;
import java.util.Map;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/checkout")
public class CheckoutServlet extends HttpServlet {

    @Override
    @SuppressWarnings("unchecked")
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        HttpSession session = request.getSession(false);

        // Check whether user is logged in
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect(
                response.encodeRedirectURL(request.getContextPath() + "/login")
            );
            return;
        }

        // Get cart from session
        Map<Integer, Integer> cart =
            (Map<Integer, Integer>) session.getAttribute("cart");

        // Get catalogue from application context
        Map<Integer, Book> catalogue =
            (Map<Integer, Book>) getServletContext().getAttribute("catalogue");

        if (cart == null || cart.isEmpty()) {
            response.getWriter().println("<h2>Your cart is empty!</h2>");
            response.getWriter().println(
                "<a href='" + response.encodeURL(
                    request.getContextPath() + "/catalog"
                ) + "'>Continue Shopping</a>"
            );
            return;
        }

        if (catalogue == null) {
            response.sendError(500, "Catalogue is unavailable");
            return;
        }

        // Include common header
        RequestDispatcher header =
            request.getRequestDispatcher("/header");

        header.include(request, response);

        double total = 0;

        response.getWriter().println("<h2>Checkout Summary</h2>");

        response.getWriter().println(
            "<table border='1' cellpadding='10'>"
        );

        response.getWriter().println(
            "<tr><th>Book</th><th>Quantity</th><th>Price</th><th>Subtotal</th></tr>"
        );

        // Display cart items
        for (Map.Entry<Integer, Integer> item : cart.entrySet()) {

            Book book = catalogue.get(item.getKey());

            if (book == null) {
                continue;
            }

            int quantity = item.getValue();
            double subtotal = book.getPrice() * quantity;

            total += subtotal;

            response.getWriter().println("<tr>");

            response.getWriter().println(
                "<td>" + escapeHtml(book.getTitle()) + "</td>"
            );

            response.getWriter().println(
                "<td>" + quantity + "</td>"
            );

            response.getWriter().println(
                "<td>Rs. " + book.getPrice() + "</td>"
            );

            response.getWriter().println(
                "<td>Rs. " + subtotal + "</td>"
            );

            response.getWriter().println("</tr>");
        }

        response.getWriter().println("</table>");

        response.getWriter().println(
            "<h3>Total: Rs. " + total + "</h3>"
        );

        // Confirm order form
        String checkoutURL = response.encodeURL(
            request.getContextPath() + "/checkout"
        );

        response.getWriter().println(
            "<form action='" + checkoutURL + "' method='post'>"
        );

        response.getWriter().println(
            "<button type='submit'>Confirm Order</button>"
        );

        response.getWriter().println("</form>");
    }

    @Override
    @SuppressWarnings("unchecked")
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws IOException, ServletException {

        HttpSession session = request.getSession(false);

        // Check login
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect(
                response.encodeRedirectURL(request.getContextPath() + "/login")
            );
            return;
        }

        // Get cart
        Map<Integer, Integer> cart =
            (Map<Integer, Integer>) session.getAttribute("cart");

        if (cart == null || cart.isEmpty()) {
            response.sendRedirect(
                response.encodeRedirectURL(request.getContextPath() + "/catalog")
            );
            return;
        }

        // Empty cart after successful checkout
        cart.clear();

        response.setContentType("text/html;charset=UTF-8");

        RequestDispatcher header =
            request.getRequestDispatcher("/header");

        header.include(request, response);

        response.getWriter().println("<h2>Order Placed Successfully!</h2>");

        response.getWriter().println(
            "<p>Thank you for shopping with us.</p>"
        );

        response.getWriter().println(
            "<a href='" + response.encodeURL(
                request.getContextPath() + "/catalog"
            ) + "'>Continue Shopping</a>"
        );
    }

    private String escapeHtml(String value) {
        return value.replace("&", "&amp;")
                    .replace("<", "&lt;")
                    .replace(">", "&gt;")
                    .replace("\"", "&quot;")
                    .replace("'", "&#39;");
    }
}
