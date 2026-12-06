package com.example.Coding_Platform.Filter;

import com.example.Coding_Platform.Service.Jwt.JwtService;
import io.jsonwebtoken.JwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Slf4j
@Configuration
@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter {
    private final JwtService jwtService;
    private final UserDetailsService userDetailsService;
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {

        final String authHeader=request.getHeader("Authorization");
        log.info("Authorization header present: {}", authHeader != null);
        if(authHeader==null|| !authHeader.startsWith("Bearer "))
        {
            filterChain.doFilter(request,response);
            return;
        }
        final String jwt=authHeader.substring(7);
        final String username;

        try{
            username=jwtService.extractUsername(jwt);
            log.info("JWT username extracted: {}", username);

        }
        catch (JwtException | IllegalArgumentException exception)
        {
            filterChain.doFilter(request,response);
            return;
        }

        if(username != null && SecurityContextHolder.getContext().getAuthentication()==null)
        {
            try
            {
                UserDetails userDetails =userDetailsService.loadUserByUsername(username);
                log.info("User loaded: {}", userDetails.getUsername());
                log.info("User enabled: {}", userDetails.isEnabled());
                log.info("Authorities: {}", userDetails.getAuthorities());
                boolean valid = jwtService.isTokenValid(jwt, userDetails);
                log.info("JWT validation result: {}", valid);
                if(userDetails.isEnabled() && valid)
                {

                    UsernamePasswordAuthenticationToken authentication= new UsernamePasswordAuthenticationToken(userDetails,null,userDetails.getAuthorities());
                    authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                    SecurityContextHolder.getContext()
                            .setAuthentication(authentication);
                }
            }
            catch (UsernameNotFoundException e)
            {

            }
        }

filterChain.doFilter(request,response);
    }
}
