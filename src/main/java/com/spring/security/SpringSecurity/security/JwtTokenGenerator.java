package com.spring.security.SpringSecurity.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;
import java.util.HashMap;

@Component
public class JwtTokenGenerator
{
    private static final String SECRET = "fb2350475519b8d93287663353f98c2ee79f123ff76412d2cd401d11035b3162";

//    public String generateToken(String username)
//    {
//        return Jwts.builder()
//                .setSubject(username)
//                .setIssuedAt(new Date())
//                .setExpiration(new Date(System.currentTimeMillis() + 3600 * 1000))
//                .addClaims(new HashMap<>())
//                .signWith(getSecretKey(), SignatureAlgorithm.HS256)
//                .compact();
//    }
//    private Key  getSecretKey()
//    {
//        return Keys.hmacShaKeyFor(SECRET.getBytes());
//    }
//
//    public Claims verifyTokenExtractAllClaims(String token)
//    {
//        return Jwts.parserBuilder()
//                .setSigningKey(getSecretKey())
//                .build()
//                .parseClaimsJws(token) .getBody();
//    }
//    public String extractUsername(String token)
//    {
//        return verifyTokenExtractAllClaims(token).getSubject();
//    }
//
//    public Date getExpirationDate(String token)
//    {
//        return verifyTokenExtractAllClaims(token).getExpiration();
//    }
//
//    public boolean isTokenExpired(String token)
//    {
//        return getExpirationDate(token).before(new Date());
//    }

   public String generateToken(String username)
   {
       return Jwts.builder()
               .setIssuedAt(new Date())
               .setSubject(username)
               .setExpiration(new Date(System.currentTimeMillis() + 15 * 60 * 1000))
               .addClaims(new HashMap<>())
               .signWith(generateSecretKey(), SignatureAlgorithm.HS256)
               .compact();
   }

   public Key generateSecretKey()
   {
       return Keys.hmacShaKeyFor(SECRET.getBytes());
   }

   public Claims validateTokenAndExtractAllClaims(String token)
   {
       return Jwts.parserBuilder()
               .setSigningKey(generateSecretKey())
               .build()
               .parseClaimsJws(token)
               .getBody();
   }

   public String extractUsernameFromClaims(String token)
   {
       return validateTokenAndExtractAllClaims(token).getSubject();
   }

   public Date getExpirationDateFromClaims(String token)
   {
       return validateTokenAndExtractAllClaims(token).getExpiration();
   }

   public Boolean isTokenExpired(String token)
   {
       return getExpirationDateFromClaims(token).before(new Date());
   }


}
