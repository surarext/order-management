package com.demofullstack.orderManagement.service;

import java.time.Instant;

import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.stereotype.Service;

@Service
public class JwtService {

    private final JwtEncoder jwtEncoder;

    public JwtService(JwtEncoder jwtEncoder) {
        this.jwtEncoder = jwtEncoder;
    }

    public String generateToken(String username) {

        Instant now = Instant.now();

        JwtClaimsSet claims = JwtClaimsSet.builder()
                .issuer("order-management")
                .subject(username)
                .issuedAt(now)
                .expiresAt(now.plusSeconds(60 * 60))
                .claim("role", "USER")
                .build();

        return jwtEncoder
                .encode(
                    JwtEncoderParameters.from(claims)
                )
                .getTokenValue();
    }
}
