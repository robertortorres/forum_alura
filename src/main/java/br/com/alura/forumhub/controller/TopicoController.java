package br.com.alura.forumhub.controller;

import br.com.alura.forumhub.domain.dto.*;
import br.com.alura.forumhub.repository.TopicoRepository;
import br.com.alura.forumhub.service.TopicoService;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/topicos")
public class TopicoController {

    private final TopicoRepository topicoRepository;
    private final TopicoService topicoService;

    public TopicoController(TopicoRepository topicoRepository, TopicoService topicoService) {
        this.topicoRepository = topicoRepository;
        this.topicoService = topicoService;
    }

    @GetMapping
    public ResponseEntity<List<DadosListagemTopico>> listar() {
        var topicos = topicoRepository.findAll(Sort.by(Sort.Direction.DESC, "dataCriacao"))
                .stream()
                .map(DadosListagemTopico::new)
                .toList();
        return ResponseEntity.ok(topicos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<DadosDetalhamentoTopico> detalhar(@PathVariable Long id) {
        var topico = topicoRepository.findById(id).orElseThrow(EntityNotFoundException::new);
        return ResponseEntity.ok(new DadosDetalhamentoTopico(topico));
    }

    @PostMapping
    @Transactional
    public ResponseEntity<DadosDetalhamentoTopico> criar(@RequestBody @Valid DadosCadastroTopico dados,
                                                        Authentication authentication,
                                                        UriComponentsBuilder uriBuilder) {
        String email = authentication.getName();
        var topico = topicoService.criar(dados, email);

        URI uri = uriBuilder.path("/topicos/{id}").buildAndExpand(topico.getId()).toUri();
        return ResponseEntity.created(uri).body(new DadosDetalhamentoTopico(topico));
    }

    @PutMapping("/{id}")
    @Transactional
    public ResponseEntity<DadosDetalhamentoTopico> atualizar(@PathVariable Long id,
                                                            @RequestBody @Valid DadosAtualizacaoTopico dados,
                                                            Authentication authentication) {
        String email = authentication.getName();
        var topico = topicoService.atualizar(id, dados, email);
        return ResponseEntity.ok(new DadosDetalhamentoTopico(topico));
    }

    @DeleteMapping("/{id}")
    @Transactional
    public ResponseEntity<Void> deletar(@PathVariable Long id, Authentication authentication) {
        String email = authentication.getName();
        topicoService.deletar(id, email);
        return ResponseEntity.noContent().build();
    }
}
