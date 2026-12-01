package com.demo.dayy2;

import java.io.IOException;
import java.util.LinkedHashMap;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req,
                         HttpServletResponse resp)
            throws IOException {

        resp.setContentType("text/html;charset=UTF-8");

        String savedUser = "";

        Cookie[] cookies = req.getCookies();

        if (cookies != null) {
            for (Cookie cookie : cookies) {
                if ("savedUser".equals(cookie.getName())) {
                    savedUser = cookie.getValue();
                    break;
                }
            }
        }

        String error = req.getParameter("error");

        String action = resp.encodeURL(req.getContextPath() + "/login");

        var out = resp.getWriter();

        out.println("<html><head><title>Book Store Login</title></head><body>");
        out.println("<h2>Online Book Store Login</h2>");

        if ("1".equals(error)) {
            out.println("<p style='color:red'>Invalid username or password!</p>");
        }

        out.println("<form method='post' action='" + action + "'>");

        out.println("Username: <input type='text' name='username' value='"
                + escapeHtml(savedUser) + "' required><br><br>");

        out.println("Password: <input type='password' name='password' required><br><br>");

        out.println("<input type='checkbox' name='remember' value='yes'> Remember username<br><br>");

        out.println("<button type='submit'>Login</button>");

        out.println("</form>");
        out.println("</body></html>");
    }

    @Override
    protected void doPost(HttpServletRequest req,
                          HttpServletResponse resp)
            throws IOException {

        String username = req.getParameter("username");
        String password = req.getParameter("password");

        if ("student".equals(username) && "java123".equals(password)) {

            HttpSession session = req.getSession(true);

            session.setAttribute("user", username);
            session.setAttribute("cart", new LinkedHashMap<Integer, Integer>());

            if ("yes".equals(req.getParameter("remember"))) {

                Cookie cookie = new Cookie("savedUser", username);
                cookie.setMaxAge(7 * 24 * 60 * 60);

                String path = req.getContextPath();
                cookie.setPath(path.isEmpty() ? "/" : path);

                resp.addCookie(cookie);
            }

            String catalogURL = req.getContextPath() + "/catalog";

            resp.sendRedirect(resp.encodeRedirectURL(catalogURL));

        } else {

            String loginURL = req.getContextPath() + "/login?error=1";

            resp.sendRedirect(resp.encodeRedirectURL(loginURL));
        }
    }

    private String escapeHtml(String value) {
        return value.replace("&", "&amp;")
                    .replace("<", "&lt;")
                    .replace(">", "&gt;")
                    .replace("\"", "&quot;")
                    .replace("'", "&#39;");
    }
}
