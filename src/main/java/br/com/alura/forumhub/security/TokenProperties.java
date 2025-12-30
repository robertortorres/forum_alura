package br.com.alura.forumhub.security;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "api.security.token")
public record TokenProperties(
        String secret,
        String issuer,
        long expirationMinutes
) {}
