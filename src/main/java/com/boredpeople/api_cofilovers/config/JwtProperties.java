package com.boredpeople.api_cofilovers.config;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

@Validated
@ConfigurationProperties(prefix = "app.security.jwt")
public record JwtProperties(

        @NotBlank
        String secret,

        @NotBlank
        String issuer,

        @NotBlank
        String audience,

        @Min(60)
        long expiration

) {

    @Override
    public String toString() {
        return "JwtProperties[secret=REDACTED]";
    }
}