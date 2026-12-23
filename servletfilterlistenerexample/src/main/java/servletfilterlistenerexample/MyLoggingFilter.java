package servletfilterlistenerexample;
 
import java.io.IOException;
import java.util.Date;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.FilterConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;


public class MyLoggingFilter implements Filter {

    @Override
    public void init(FilterConfig config)     throws ServletException {
        System.out.println("Filter Initialized");
    }

    @Override
    public void doFilter(ServletRequest request,  ServletResponse response,   FilterChain chain)  throws IOException, ServletException {

        System.out.println("Request received at: " + new Date());

        System.out.println("Request is going to Servlet");

        // Forward request to next filter or servlet
        chain.doFilter(request, response);

        System.out.println("Response is going back to browser");
    }

    @Override
    public void destroy() {       System.out.println("Filter Destroyed");    }
}