package servletfilterlistenerexample;
import java.io.IOException;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.FilterConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/createSession")
public class CreateSessionServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,              HttpServletResponse response) throws IOException {

        HttpSession session = request.getSession();

        session.setAttribute("username", "Amit");

        response.getWriter().println(   "Session Created: " + session.getId()
        );
    }
}