package br.com.alura.forumhub.controller;

import br.com.alura.forumhub.domain.dto.DadosLogin;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest(properties = "spring.config.name=application-test")
@AutoConfigureMockMvc
@ActiveProfiles("test")
class TopicoControllerTest {

    @Autowired MockMvc mvc;
    @Autowired ObjectMapper mapper;

    private String token(String email, String senha) throws Exception {
        var body = mapper.writeValueAsString(new DadosLogin(email, senha));
        var result = mvc.perform(post("/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isOk())
                .andReturn();

        JsonNode json = mapper.readTree(result.getResponse().getContentAsString());
        return json.get("token").asText();
    }

    @Test
    void deveRetornar401AoCriarTopicoSemToken() throws Exception {
        mvc.perform(post("/topicos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{"titulo":"t","mensagem":"m","curso":"Java"}"))
                .andExpect(status().isUnauthorized());
    }

    @Test
    void deveCriarTopicoComToken_eRetornar201() throws Exception {
        String jwt = token("alice@forum.com", "123456");

        mvc.perform(post("/topicos")
                        .header("Authorization", "Bearer " + jwt)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{"titulo":"Novo","mensagem":"Teste","curso":"Java"}"))
                .andExpect(status().isCreated())
                .andExpect(header().exists("Location"))
                .andExpect(jsonPath("$.id").exists());
    }

    @Test
    void deveRetornar403AoDeletarTopicoDeOutroAutor() throws Exception {
        // tópico 2 é do Bob (data.sql). Alice tenta deletar => 403
        String jwtAlice = token("alice@forum.com", "123456");

        mvc.perform(delete("/topicos/2")
                        .header("Authorization", "Bearer " + jwtAlice))
                .andExpect(status().isForbidden());
    }

    @Test
    void deveDeletarTopicoDoProprioAutor_eRetornar204() throws Exception {
        // tópico 1 é da Alice. Alice deleta => 204
        String jwtAlice = token("alice@forum.com", "123456");

        mvc.perform(delete("/topicos/1")
                        .header("Authorization", "Bearer " + jwtAlice))
                .andExpect(status().isNoContent());
    }
}
