package com.boredpeople.api_cofilovers.services;

import com.boredpeople.api_cofilovers.exceptions.BusinessException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Base64;

@Service
public class CanjeTokenService {

    private static final int TOKEN_BYTES = 32;

    private final SecureRandom secureRandom = new SecureRandom();


    public String generarToken() {

        byte[] bytes = new byte[TOKEN_BYTES];

        secureRandom.nextBytes(bytes);

        return Base64.getUrlEncoder().withoutPadding().encodeToString(bytes);
    }


    public byte[] calcularHash(String token) {

        try {

            MessageDigest digest = MessageDigest.getInstance("SHA-256");

            return digest.digest(token.getBytes(StandardCharsets.UTF_8));

        } catch (NoSuchAlgorithmException ex) {

            throw new BusinessException(

                    HttpStatus.INTERNAL_SERVER_ERROR, "REDEMPTION_TOKEN_ERROR", "No fue posible procesar el código de canje"

            );
        }
    }
}