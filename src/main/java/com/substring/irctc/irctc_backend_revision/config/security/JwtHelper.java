package com.substring.irctc.irctc_backend_revision.config.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import jakarta.annotation.PostConstruct;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;

//method to perform jwt related operations(this class will be constants)
@Component
public class JwtHelper {

    private static final long JWT_VALIDITY=5_60*1000;//5 minute
    private final String SECRET="asohgfasogfasiogfhaosfakshfgoafghasihfgoasghiasfgiowhtioawhtosagbkasbgoasghgiasghasoghaskgbfasoghoasghisa";

    private Key key;

    //generate token
    @PostConstruct
    public void init(){
        this.key= Keys.hmacShaKeyFor(SECRET.getBytes());
    }

    //get username from token
    public String generateToken(UserDetails userDetails){
        return Jwts.builder()
                .setSubject(userDetails.getUsername())
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis()+JWT_VALIDITY))
                .signWith(key, SignatureAlgorithm.HS512)
                .compact();
    }


    //get username from token
    public String getUsernameFromToken(String token){
      return getClaims(token).getSubject();
    }

    //check all claims from token
    public Claims getClaims(String token){
        return Jwts.parserBuilder()
                .setSigningKey(key) // key should be SecretKey or Key object
                .build()
                .parseClaimsJws(token)
                .getBody();

        }

        //validate token
    public boolean isTokenValid(String token,UserDetails userDetails){

        String username=getUsernameFromToken(token);
        return username.equals(userDetails.getUsername()) && !isTokenExpired(token);

    }

    //check token expiration
    private boolean isTokenExpired(String token) {
        return getClaims(token).getExpiration().before(new Date());
    }

    //refresh token information
}
