package com.tcs.finalSolveWingsOne1.JwtConfig;

import com.tcs.finalSolveWingsOne1.Utilities.Utility;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class ApiAuthenticationFilter extends OncePerRequestFilter {

    @Autowired
    JwtUtil jwtUtility;
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {



        String authHeader = request.getHeader(Utility.JWT_TOKEN_KEYWORD);

        String token=null;
        if(authHeader!=null&&!authHeader.trim().isEmpty()&&authHeader.startsWith("Bearer "))
        {
            token=authHeader.substring(7);

            if(SecurityContextHolder.getContext().getAuthentication()==null)
            {
                try{
                    UserDetails userDetails = jwtUtility.getUser(token);

                    if (jwtUtility.validateToken(token)) {
                        UsernamePasswordAuthenticationToken usernamePasswordAuthenticationToken = new UsernamePasswordAuthenticationToken(userDetails.getUsername(), null, userDetails.getAuthorities());
                        usernamePasswordAuthenticationToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                        SecurityContextHolder.getContext().setAuthentication(usernamePasswordAuthenticationToken);
                    }



                }catch (Exception e)
                {
                    e.printStackTrace();

                }
            }
        }

        filterChain.doFilter(request,response);

    }
}
