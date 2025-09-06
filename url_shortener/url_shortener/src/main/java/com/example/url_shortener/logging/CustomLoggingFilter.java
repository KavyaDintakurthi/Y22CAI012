package com.example.url_shortener.logging;
import com.example.url_shortener.logging.CustomLogger;
import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.time.Instant;

@Component
public class CustomLoggingFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;
        CustomLogger.log("HTTP_REQUEST", req.getMethod() + " " + req.getRequestURI() + " at " + Instant.now());

        chain.doFilter(request, response);
    }
}