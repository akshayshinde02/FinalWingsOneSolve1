package com.tcs.finalSolveWingsOne1.JwtConfig;


import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;

@Component
public class JwtUtil {
    @Value("${jwt.secret}")
    private String secretKey;
    @Value("${jwt.token.validity}")
    private Long tokenValidity;



    private SecretKey getKey()
    {
        byte[] bytesArr = Decoders.BASE64.decode(secretKey);

        if(bytesArr.length<32)
        {
            throw new IllegalArgumentException("Size of the secret key must be greater than 32");
        }
        return Keys.hmacShaKeyFor(bytesArr);



    }

    public String generateKey(String username)
    {
        return Jwts.builder().setSubject(username)
                .setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(new Date(System.currentTimeMillis()+tokenValidity))
                .signWith(getKey(), SignatureAlgorithm.HS256).compact();

    }

    public Claims extractAllClaims(final String token)
    {
        return Jwts.parserBuilder().setSigningKey(getKey()).build().parseClaimsJws(token).getBody();
    }

    public String extractSubject(String token)
    {
        Claims claims = extractAllClaims(token);
        String subject = claims.getSubject();
        return subject;


    }


    public Date extractExpiration(final String token)

    {
        Claims claims = extractAllClaims(token);
        return claims.getExpiration();
    }

    @Autowired
    UserDetailsService userDetailsService;
    public UserDetails getUser(final String token)
    {
        String subject = extractSubject(token);
        UserDetails userDetails = userDetailsService.loadUserByUsername(subject);
        return userDetails;

    }

    public boolean validateToken(final String token)
    {
        Date expirationDate = extractExpiration(token);
        if (expirationDate.before(new Date())) {
            throw new ExpiredJwtException(null, null, "Your Token is Expired");


        }
        else{
            return true;

        }



    }



}
