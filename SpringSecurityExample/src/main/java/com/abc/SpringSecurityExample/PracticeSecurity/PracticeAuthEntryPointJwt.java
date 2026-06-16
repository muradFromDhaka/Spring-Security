package com.abc.SpringSecurityExample.PracticeSecurity;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.MediaType;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class PracticeAuthEntryPointJwt implements AuthenticationEntryPoint {

    private static final Logger logger = LoggerFactory.getLogger(PracticeAuthEntryPointJwt.class);

    @Override
    public void commence(HttpServletRequest request,
                         HttpServletResponse response,
                         AuthenticationException authException) throws IOException, ServletException {

        logger.error("Unauthorized " + authException.getMessage());

        response.setContentType(MediaType.APPLICATION_JSON_VALUE);
        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);

        final Map<String, Object> body = new HashMap<>();
        body.put("status", HttpServletResponse.SC_UNAUTHORIZED);
        body.put("error", "Unauthorized");
        body.put("timestamp", new Date());
        body.put("message", getCustomMessage(request, authException));
        body.put("Path", request.getServletPath());
        body.put("Method", request.getMethod());

        final ObjectMapper mapper = new ObjectMapper();
        mapper.writeValue(response.getOutputStream(),body);
    }

    private String getCustomMessage(HttpServletRequest request,
                                    AuthenticationException authException){
        String message = authException.getMessage();
        if(message != null && (message.contains("JWT") || message.contains("token"))){
            String authHeader = request.getHeader("Authorization");
            if(authHeader == null){
                return "Missing Authentication Header";
            } else if (!authHeader.startsWith("Bearer ")) {
                return "Invalid authorization header format: expected 'Bearer <token>' ";
            }else {
                return "token expired or invalid";
            }
        }

        return "Authentication failed.";
    }
}
