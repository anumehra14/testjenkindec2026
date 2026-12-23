package servletfilterlistenerexample;
 
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebListener;

@WebListener
public class MyContextListener     implements ServletContextListener {

    @Override
    public void contextInitialized( ServletContextEvent event) {

        System.out.println("Application Started");

        ServletContext context =  event.getServletContext();

        context.setAttribute("collegeName", "CDAC Noida");
    }

    @Override
    public void contextDestroyed( ServletContextEvent event) {

        System.out.println("Application Stopped");
    }
}