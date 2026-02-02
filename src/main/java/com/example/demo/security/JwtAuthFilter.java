package com.example.demo.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.ArrayList;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

/**
 * The type Jwt auth filter.
 */
@Component
public class JwtAuthFilter extends OncePerRequestFilter {

  @Autowired
  private JwtUtil jwtUtil;

  @Override
  protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response,
      FilterChain chain)
      throws ServletException, IOException {

    // Only apply JWT filter to /api/** endpoints
    String path = request.getRequestURI();
    if (path.startsWith("/api/")) {
      String header = request.getHeader("Authorization");

      if (header != null && header.startsWith("Bearer ")) {
        System.out.println("header" + header);
        String token = header.substring(7);
        System.out.println("token" + token);

        if (jwtUtil.validateToken(token)) {
          String username = jwtUtil.extractUsername(token);
          UsernamePasswordAuthenticationToken auth =
              new UsernamePasswordAuthenticationToken(username, null, new ArrayList<>());
          SecurityContextHolder.getContext().setAuthentication(auth);
        }
      }
    }

    chain.doFilter(request, response);
  }
}
