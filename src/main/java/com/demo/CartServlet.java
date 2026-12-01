
package com.demo;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;

@WebServlet("/cart")
public class CartServlet extends HttpServlet {

    @SuppressWarnings("unchecked")
    @Override
    protected void doGet(HttpServletRequest req,
                         HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession();

        Map<Integer, Integer> cart =
                (Map<Integer, Integer>) session.getAttribute("cart");

        if (cart == null) {
            cart = new LinkedHashMap<>();
            session.setAttribute("cart", cart);
        }

        // Get book catalogue from application scope
        Map<Integer, Book> catalogue =
                (Map<Integer, Book>) getServletContext()
                        .getAttribute("catalogue");

        // Create sample catalogue if not already initialized
        if (catalogue == null) {
            catalogue = new LinkedHashMap<>();

            catalogue.put(1, new Book(
                    1, "Java Programming", "James Gosling", 500.0));

            catalogue.put(2, new Book(
                    2, "Python Programming", "Guido van Rossum", 400.0));

            catalogue.put(3, new Book(
                    3, "Database Management", "C. J. Date", 600.0));

            getServletContext().setAttribute("catalogue", catalogue);
        }

        String action = req.getParameter("action");

        // Add book to cart
        if ("add".equals(action)) {

            int id = Integer.parseInt(req.getParameter("id"));

            if (catalogue.containsKey(id)) {
                cart.merge(id, 1, Integer::sum);
            }

            resp.sendRedirect(
                    resp.encodeRedirectURL(
                            req.getContextPath() + "/cart"));

            return;
        }

        // Remove book from cart
        if ("remove".equals(action)) {

            int id = Integer.parseInt(req.getParameter("id"));
            cart.remove(id);

            resp.sendRedirect(
                    resp.encodeRedirectURL(
                            req.getContextPath() + "/cart"));

            return;
        }

        // Display cart
        resp.setContentType("text/html");
        resp.setCharacterEncoding("UTF-8");

        var out = resp.getWriter();

        out.println("<html><head><title>Shopping Cart</title></head>");
        out.println("<body>");

        out.println("<h2>Shopping Cart</h2>");

        out.println("<table border='1' cellpadding='10'>");
        out.println("<tr>");
        out.println("<th>Book</th>");
        out.println("<th>Author</th>");
        out.println("<th>Price</th>");
        out.println("<th>Quantity</th>");
        out.println("<th>Subtotal</th>");
        out.println("<th>Action</th>");
        out.println("</tr>");

        double total = 0;

        for (Map.Entry<Integer, Integer> entry : cart.entrySet()) {

            int id = entry.getKey();
            int quantity = entry.getValue();

            Book book = catalogue.get(id);

            if (book != null) {

                double subtotal = book.getPrice() * quantity;
                total += subtotal;

                out.println("<tr>");

                out.println("<td>" + book.getTitle() + "</td>");
                out.println("<td>" + book.getAuthor() + "</td>");
                out.println("<td>" + book.getPrice() + "</td>");
                out.println("<td>" + quantity + "</td>");
                out.println("<td>" + subtotal + "</td>");

                out.println("<td><a href='cart?action=remove&id="
                        + id + "'>Remove</a></td>");

                out.println("</tr>");
            }
        }

        out.println("</table>");

        out.println("<h3>Total: ₹" + total + "</h3>");

        out.println("<a href='cart?action=add&id=1'>");
        out.println("Add Java Book</a>");

        out.println("<br><br>");

        out.println("<a href='cart?action=add&id=2'>");
        out.println("Add Python Book</a>");

        out.println("<br><br>");

        out.println("<a href='cart?action=add&id=3'>");
        out.println("Add Database Book</a>");

        out.println("</body></html>");
    }
}

