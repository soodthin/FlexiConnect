/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.soodthin.utils;
import com.nimbusds.jose.*;
import com.nimbusds.jose.crypto.*;
import com.nimbusds.jwt.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.Date;

/**
 *
 * @author ADMIN
 */
@Component
public class JwtUtils {

    private static String secret;
    private static final long EXPIRATION_MS = 86400000; // 1 ngày

    @Value("${JWT_SECRET:}")
    public void setSecret(String jwtSecret) {
        if (jwtSecret == null || jwtSecret.trim().length() < 32) {
            throw new IllegalStateException("JWT_SECRET environment variable must be set and at least 32 characters long.");
        }
        JwtUtils.secret = jwtSecret.trim();
    }

    private static String requireSecret() {
        if (secret == null || secret.length() < 32) {
            throw new IllegalStateException("JWT_SECRET is not configured.");
        }
        return secret;
    }

    public static String generateToken(String username, String role) throws Exception {
        JWSSigner signer = new MACSigner(requireSecret());

        JWTClaimsSet claimsSet = new JWTClaimsSet.Builder()
            .subject(username)
            .claim("role", "ROLE_" + role.toUpperCase())
            .expirationTime(new Date(System.currentTimeMillis() + EXPIRATION_MS))
            .issueTime(new Date())
            .build();

        SignedJWT signedJWT = new SignedJWT(
            new JWSHeader(JWSAlgorithm.HS256),
            claimsSet
        );

        signedJWT.sign(signer);
        return signedJWT.serialize();
    }

    public static String validateTokenAndGetUsername(String token) throws Exception {
        SignedJWT signedJWT = SignedJWT.parse(token);
        JWSVerifier verifier = new MACVerifier(requireSecret());

        if (signedJWT.verify(verifier)) {
            Date expiration = signedJWT.getJWTClaimsSet().getExpirationTime();
            if (expiration.after(new Date())) {
                return signedJWT.getJWTClaimsSet().getSubject();
            }
        }
        return null;
    }

    public static String getRoleFromToken(String token) throws Exception {
        SignedJWT signedJWT = SignedJWT.parse(token);
        return signedJWT.getJWTClaimsSet().getStringClaim("role");
    }
}
