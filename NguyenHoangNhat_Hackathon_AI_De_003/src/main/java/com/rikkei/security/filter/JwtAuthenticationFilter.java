package com.rikkei.security.filter;

import com.rikkei.security.exception.JwtAuthenticationException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import io.jsonwebtoken.security.SecurityException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final String SECRET_KEY =
            "rikkei_secret_key_super_secure_do_not_share";

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {

        String authHeader =
                request.getHeader("Authorization");

        if (authHeader != null &&
                authHeader.startsWith("Bearer ")) {

            String token = authHeader.substring(7);

            try {

                String username = Jwts.parserBuilder()

                        .setSigningKey(Keys.hmacShaKeyFor(
                                SECRET_KEY.getBytes(StandardCharsets.UTF_8)))

                        .build()

                        .parseClaimsJws(token)

                        .getBody()

                        .getSubject();

                if (username != null &&
                        SecurityContextHolder.getContext()
                                .getAuthentication() == null) {

                    // Set Authentication

                }

            } catch (SecurityException ex) {

                throw new JwtAuthenticationException(
                        "Invalid JWT Token");

            }

        }

        filterChain.doFilter(request, response);

    }

}