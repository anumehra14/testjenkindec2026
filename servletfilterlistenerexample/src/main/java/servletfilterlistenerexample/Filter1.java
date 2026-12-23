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
@WebFilter("/hello")
public class Filter1 implements Filter {

    public void doFilter(ServletRequest request,       ServletResponse response,     FilterChain chain)  throws IOException, ServletException {

        System.out.println("Filter 1: Before Servlet");

        chain.doFilter(request, response);

        System.out.println("Filter 1: After Servlet");
    }
}