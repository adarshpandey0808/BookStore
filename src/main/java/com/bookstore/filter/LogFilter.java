
package com.bookstore.filter;

import java.io.IOException;
import java.time.LocalDateTime;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.FilterConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;

@WebFilter("/*")
public class LogFilter implements Filter {

    @Override
    public void init(FilterConfig config) throws ServletException {
        System.out.println("LogFilter initialized.");
    }

    @Override
    public void doFilter(ServletRequest request,
                         ServletResponse response,
                         FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;

        System.out.println("========== REQUEST LOG ==========");
        System.out.println("URL: " + req.getRequestURL());
        System.out.println("Method: " + req.getMethod());
        System.out.println("Time: " + LocalDateTime.now());
        System.out.println("=================================");

        chain.doFilter(request, response);
    }

    @Override
    public void destroy() {
        System.out.println("LogFilter destroyed.");
    }
}
