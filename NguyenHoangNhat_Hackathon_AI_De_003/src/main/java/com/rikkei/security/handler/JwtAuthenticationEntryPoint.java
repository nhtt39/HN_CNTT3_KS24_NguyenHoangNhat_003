package com.rikkei.security.handler;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.rikkei.security.dto.ErrorResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;

import java.io.IOException;

public class JwtAuthenticationEntryPoint implements AuthenticationEntryPoint {

    @Override
    public void commence(HttpServletRequest request,
                         HttpServletResponse response,
                         AuthenticationException authException)
            throws IOException {

        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);

        response.setContentType("application/json");

        ErrorResponse error = new ErrorResponse(
                "UNAUTHORIZED",
                authException.getMessage()
        );

        new ObjectMapper().writeValue(response.getWriter(), error);

    }

}