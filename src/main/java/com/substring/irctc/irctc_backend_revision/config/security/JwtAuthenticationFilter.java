package com.substring.irctc.irctc_backend_revision.config.security;

import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.MalformedJwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    //it will work before API
    private JwtHelper  jwtHelper;
    private UserDetailsService userDetailsService;

    public JwtAuthenticationFilter(JwtHelper jwtHelper, UserDetailsService userDetailsService) {
        this.jwtHelper = jwtHelper;
        this.userDetailsService = userDetailsService;
    }

    //har ek request se pehle
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {

        //Bearer
        String authorizationHeader= request.getHeader("Authorization");
        String username=null;
        String token=null;

        if(authorizationHeader!=null && authorizationHeader.startsWith("Bearer")){

            try {
                token=authorizationHeader.substring(7).trim();
                username = jwtHelper.getUsernameFromToken(token);

                if(username!=null && SecurityContextHolder.getContext().getAuthentication()==null){
                    UserDetails userDetails = userDetailsService.loadUserByUsername(username);

                    if(jwtHelper.isTokenValid(token,userDetails)){

                        UsernamePasswordAuthenticationToken authentication=
                                new UsernamePasswordAuthenticationToken(userDetails,null,userDetails.getAuthorities());

                        authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                        //security context main data add karna hai
                        SecurityContextHolder.getContext().setAuthentication(authentication);
                    }
                }

            }catch (IllegalArgumentException ex){
                System.out.println("unable to get Jwt token");
                ex.printStackTrace();
            }catch(ExpiredJwtException ex){
                System.out.println("Jwt token has expired");
                ex.printStackTrace();
            }catch(MalformedJwtException ex){
                System.out.println("Invalid JWT token");
                ex.printStackTrace();
            }catch (Exception e){
                System.out.println("Invalid token");
                e.printStackTrace();
            }

            //check token is valid

        }else{
            System.out.println("Invalid Authorization Header");
        }
        //ye request ko aage ko forward kar dega
        filterChain.doFilter(request,response);
    }
}
