/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.santiago.Ea3.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import java.io.IOException;
import java.util.Collections;

@Component
public class JwtFilter extends OncePerRequestFilter {

    @Autowired
    private JwtUtil jwtUtil;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {
        
        String authorizationHeader = request.getHeader("Authorization");
    
        String token = null;
        String email = null;

        if (authorizationHeader != null && authorizationHeader.startsWith("Bearer ")) {
            token = authorizationHeader.substring(7);
            System.out.println("Token recibido: " + token);
            if (jwtUtil.validarToken(token)) {
                email = jwtUtil.obtenerEmailDeToken(token);
               
            } else {
               System.out.println("¡Error! El token NO es válido para JwtUtil"); 
            }
        }

       
        if (email != null && SecurityContextHolder.getContext().getAuthentication() == null) {
            String rol = jwtUtil.obtenerRolDeToken(token);
            // Spring Security necesita el rol con el prefijo "ROLE_" para usar hasRole()
            SimpleGrantedAuthority authority = new SimpleGrantedAuthority("ROLE_" + rol.toUpperCase());
            UsernamePasswordAuthenticationToken authenticationToken =
                    new UsernamePasswordAuthenticationToken(email, null, Collections.singletonList(authority));
            
            // Guardamos la autenticación en el contexto de Spring
            SecurityContextHolder.getContext().setAuthentication(authenticationToken);
        }
        // Continuar con la petición
        filterChain.doFilter(request, response);
    }
}
