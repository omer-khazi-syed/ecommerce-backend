package com.omer.ecommercebackend.security;


import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;

import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;


import java.io.IOException;
import java.util.Collections;


@Component
public class JwtFilter extends OncePerRequestFilter {


    @Autowired
    private JwtService jwtService;



    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain
    )
            throws ServletException, IOException {


        String path = request.getRequestURI();


        // register aur login ko skip karo
        if(path.startsWith("/api/users")){
            filterChain.doFilter(request,response);
            return;
        }


        String header = request.getHeader("Authorization");


        if(header != null && header.startsWith("Bearer ")){

            String token = header.substring(7);


            if(jwtService.validateToken(token)){


                String email = jwtService.extractEmail(token);


                UserDetails user =
                        User.withUsername(email)
                                .password("")
                                .authorities(Collections.emptyList())
                                .build();



                UsernamePasswordAuthenticationToken auth =
                        new UsernamePasswordAuthenticationToken(
                                user,
                                null,
                                user.getAuthorities()
                        );


                SecurityContextHolder
                        .getContext()
                        .setAuthentication(auth);

            }

        }


        filterChain.doFilter(request,response);

    }

}