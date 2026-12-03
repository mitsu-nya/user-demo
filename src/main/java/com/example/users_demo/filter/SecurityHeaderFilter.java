package com.example.users_demo.filter;

import java.io.IOException;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.stereotype.Component;

@Component
public class SecurityHeaderFilter implements Filter {

    @Override
    public void doFilter(
            ServletRequest request,
            ServletResponse response,
            FilterChain chain
        )
        throws IOException, ServletException{

            HttpServletResponse res = 
                (HttpServletResponse) response;

            res.setHeader(
                "X-Frame-Options",
                "DENY"
            );

            res.setHeader(
                "Cache-Control",
                "no-store"
            );

            chain.doFilter(request, response);
        }
}