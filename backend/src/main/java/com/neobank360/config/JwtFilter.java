package com.neobank360.config;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.*;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;

@Component
public class JwtFilter extends OncePerRequestFilter {

    private final JwtUtil jwtUtil;

    public JwtFilter(JwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain
    ) throws ServletException, IOException {

        if ("OPTIONS".equalsIgnoreCase(request.getMethod()) ||
            request.getServletPath().startsWith("/api/auth/")) {

            filterChain.doFilter(request, response);
            return;
        }

        String header = request.getHeader("Authorization");

        if (header != null && header.startsWith("Bearer ")) {

            String token = header.substring(7);

            try {
                if (jwtUtil.isTokenValid(token)
                        && SecurityContextHolder.getContext().getAuthentication() == null) {

                	Claims claims = jwtUtil.extractAllClaims(token);

                	String email = claims.getSubject(); // ✅ FIX
                	String role = claims.get("role").toString();

                	List<SimpleGrantedAuthority> authorities =
                	        List.of(new SimpleGrantedAuthority("ROLE_" + role));

                	UsernamePasswordAuthenticationToken auth =
                	        new UsernamePasswordAuthenticationToken(
                	                email, null, authorities
                	        );

                	auth.setDetails(
                	        new WebAuthenticationDetailsSource()
                	                .buildDetails(request)
                	);

                	SecurityContextHolder
                	        .getContext()
                	        .setAuthentication(auth);
                }
            } catch (JwtException ex) {
                response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                response.getWriter().write("Invalid or expired JWT");
                return;
            }
        }

        filterChain.doFilter(request, response);
    }
}