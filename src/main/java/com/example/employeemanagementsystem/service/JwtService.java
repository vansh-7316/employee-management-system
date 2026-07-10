package com.example.employeemanagementsystem.service;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Date;


@Service
public class JwtService {


    private static final String SECRET_KEY =
            "mySuperSecretKeyForJwtTokenGeneration123456789";


    private SecretKey getKey(){

        return Keys.hmacShaKeyFor(
                SECRET_KEY.getBytes()
        );
    }



    public String generateToken(
            UserDetails userDetails
    ){

        return Jwts.builder()

                .subject(userDetails.getUsername())

                .issuedAt(new Date())

                .expiration(
                        new Date(
                                System.currentTimeMillis()
                                        + 86400000
                        )
                )

                .signWith(getKey())

                .compact();
    }



    public String extractUsername(
            String token
    ){

        return Jwts.parser()

                .verifyWith(getKey())

                .build()

                .parseSignedClaims(token)

                .getPayload()

                .getSubject();

    }



    public boolean isTokenValid(
            String token,
            UserDetails userDetails
    ){

        String username =
                extractUsername(token);


        return username.equals(
                userDetails.getUsername()
        );
    }

}