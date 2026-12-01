


import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebInitParam;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(
    name = "hello",
    urlPatterns = {"/hello", "/hi"},
    initParams = @WebInitParam(
        name = "greeting",
        value = "Welcome"
    ),
    loadOnStartup = 1
)
public class HelloServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        String greeting = getServletConfig()
                .getInitParameter("greeting");

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        out.println("<html><body>");
        out.println("<h1>" + greeting + "!</h1>");
        out.println("<p>Servlet using annotations</p>");
        out.println("</body></html>");
    }
}
