package br.com.alura.forumhub.security;

import br.com.alura.forumhub.domain.Usuario;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Date;

@Service
public class TokenService {

    private final TokenProperties props;
    private final SecretKey key;

    public TokenService(TokenProperties props) {
        this.props = props;
        // JJWT requires a key with enough length for HS256; ensure >= 32 bytes.
        String secret = props.secret();
        if (secret == null || secret.length() < 32) {
            secret = (secret == null ? "" : secret) + "01234567890123456789012345678901";
            secret = secret.substring(0, 32);
        }
        this.key = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
    }

    public String gerarToken(Usuario usuario) {
        Instant agora = Instant.now();
        Instant exp = agora.plus(props.expirationMinutes(), ChronoUnit.MINUTES);

        return Jwts.builder()
                .issuer(props.issuer())
                .subject(usuario.getEmail())
                .issuedAt(Date.from(agora))
                .expiration(Date.from(exp))
                .signWith(key)
                .compact();
    }

    public String validarEObterSubject(String token) {
        return Jwts.parser()
                .verifyWith(key)
                .build()
                .parseSignedClaims(token)
                .getPayload()
                .getSubject();
    }
}
