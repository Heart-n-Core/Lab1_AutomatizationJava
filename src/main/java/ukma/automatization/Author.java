package ukma.automatization;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(name = "authorServlet", value = "/author")
public class Author extends HttpServlet {
    private final String author = "Ivan Sosniuk";

    public void init() {

    }

    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setContentType("text/html");

        PrintWriter out = response.getWriter();
        out.println("<html><body>");
        out.println("<h2> Author: " + author + "</h2>");
        out.println("<a href=\"monitor\">System monitor</a>");
        out.println("</body></html>");
    }

    public void destroy() {

    }
}