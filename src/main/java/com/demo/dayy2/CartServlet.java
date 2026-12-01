package com.demo.dayy2;

import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/cart")
public class CartServlet extends HttpServlet {

    @SuppressWarnings("unchecked")
    @Override
    protected void doGet(HttpServletRequest req,
                         HttpServletResponse resp)
            throws ServletException, IOException {

        resp.setContentType("text/html;charset=UTF-8");

        HttpSession session = req.getSession(false);

        if (session == null || session.getAttribute("user") == null) {
            resp.sendRedirect(resp.encodeRedirectURL(
                    req.getContextPath() + "/login"));
            return;
        }

        Map<Integer, Integer> cart =
                (Map<Integer, Integer>) session.getAttribute("cart");

        Map<Integer, Book> catalogue =
                (Map<Integer, Book>) getServletContext()
                        .getAttribute("catalogue");

        if (catalogue == null) {
            resp.sendError(500, "Book catalogue is unavailable");
            return;
        }

        if (cart == null) {
            cart = new LinkedHashMap<>();
            session.setAttribute("cart", cart);
        }

        String action = req.getParameter("action");

        if ("add".equals(action) || "remove".equals(action)) {

            String idParameter = req.getParameter("id");
            int id;

            try {
                id = Integer.parseInt(idParameter);
            } catch (NumberFormatException e) {
                resp.sendError(404, "Invalid book ID");
                return;
            }

            if (!catalogue.containsKey(id)) {
                resp.sendError(404, "Book not found");
                return;
            }

            if ("add".equals(action)) {
                cart.merge(id, 1, Integer::sum);
            } else {
                cart.remove(id);
            }

            resp.sendRedirect(resp.encodeRedirectURL(
                    req.getContextPath() + "/cart"));
            return;
        }

        RequestDispatcher header = req.getRequestDispatcher("/header");
        header.include(req, resp);

        var out = resp.getWriter();

        out.println("<h2>Shopping Cart</h2>");
        out.println("<table border='1' cellpadding='10'>");
        out.println("<tr><th>Book</th><th>Author</th><th>Price</th>"
                + "<th>Quantity</th><th>Subtotal</th><th>Action</th></tr>");

        double total = 0;

        for (Map.Entry<Integer, Integer> entry : cart.entrySet()) {

            Book book = catalogue.get(entry.getKey());

            if (book == null) {
                continue;
            }

            int quantity = entry.getValue();
            double subtotal = book.getPrice() * quantity;
            total += subtotal;

            String removeURL = resp.encodeURL(
                    req.getContextPath() + "/cart?action=remove&id=" + book.getId());

            out.println("<tr>");
            out.println("<td>" + escapeHtml(book.getTitle()) + "</td>");
            out.println("<td>" + escapeHtml(book.getAuthor()) + "</td>");
            out.println("<td>Rs. " + book.getPrice() + "</td>");
            out.println("<td>" + quantity + "</td>");
            out.println("<td>Rs. " + subtotal + "</td>");
            out.println("<td><a href='" + removeURL + "'>Remove</a></td>");
            out.println("</tr>");
        }

        out.println("</table>");
        out.println("<h3>Total: Rs. " + total + "</h3>");

        out.println("<a href='" + resp.encodeURL(
                req.getContextPath() + "/catalog") + "'>Continue Shopping</a>");

        out.println("<br><br>");

        out.println("<a href='" + resp.encodeURL(
                req.getContextPath() + "/checkout") + "'>Proceed to Checkout</a>");
    }

    private String escapeHtml(String value) {
        return value.replace("&", "&amp;")
                    .replace("<", "&lt;")
                    .replace(">", "&gt;")
                    .replace("\"", "&quot;")
                    .replace("'", "&#39;");
    }
}
