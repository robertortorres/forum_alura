package br.com.alura.forumhub.controller;

import br.com.alura.forumhub.domain.dto.DadosLogin;
import br.com.alura.forumhub.domain.dto.DadosTokenJWT;
import br.com.alura.forumhub.security.TokenService;
import br.com.alura.forumhub.security.UserDetailsImpl;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AutenticacaoController {

    private final AuthenticationManager authenticationManager;
    private final TokenService tokenService;

    public AutenticacaoController(AuthenticationManager authenticationManager, TokenService tokenService) {
        this.authenticationManager = authenticationManager;
        this.tokenService = tokenService;
    }

    @PostMapping("/login")
    public ResponseEntity<DadosTokenJWT> login(@RequestBody @Valid DadosLogin dados) {
        Authentication authToken = new UsernamePasswordAuthenticationToken(dados.email(), dados.senha());
        var authentication = authenticationManager.authenticate(authToken);

        var principal = (UserDetailsImpl) authentication.getPrincipal();
        var token = tokenService.gerarToken(principal.getUsuario());

        return ResponseEntity.ok(new DadosTokenJWT(token));
    }
}
