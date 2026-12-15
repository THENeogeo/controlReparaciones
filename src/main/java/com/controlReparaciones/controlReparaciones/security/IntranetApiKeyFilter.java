/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.controlReparaciones.controlReparaciones.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Collections;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

/**
 *
 * @author gramirez25
 */

@Component
public class IntranetApiKeyFilter extends OncePerRequestFilter {
    
    @Value("${intranet.api-key}")
    private String expectedApiKey;
    
    @Override
    protected void doFilterInternal(HttpServletRequest request,  HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        
        String apiKey = request.getHeader("X-Api-Key");

        if (expectedApiKey != null && expectedApiKey.equals(apiKey)
                && SecurityContextHolder.getContext().getAuthentication() == null) {

            String expediente = request.getHeader("X-Expediente");
            String principal = (expediente != null && !expediente.isEmpty())
                    ? "INTRANET_" + expediente
                    : "INTRANET_PROXY";

            UsernamePasswordAuthenticationToken auth = new UsernamePasswordAuthenticationToken(
                    principal,
                    null,
                    Collections.singletonList(new SimpleGrantedAuthority("ROLE_INTRANET"))
            );
            SecurityContextHolder.getContext().setAuthentication(auth);
        }

        filterChain.doFilter(request, response);
        
    }
    
}
