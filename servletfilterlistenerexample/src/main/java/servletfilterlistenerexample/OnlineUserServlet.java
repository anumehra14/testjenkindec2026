package servletfilterlistenerexample;


import jakarta.servlet.http.*;

import java.io.IOException;

import jakarta.servlet.annotation.WebListener;
import jakarta.servlet.annotation.WebServlet;

@WebServlet("/online")
public class OnlineUserServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,  HttpServletResponse response)  throws IOException 
    {

        response.setContentType("text/html");

        response.getWriter().println("<h2>Online Users: " +MySessionListener.getUserCount() + "</h2>");
    }
}