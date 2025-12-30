package br.com.alura.forumhub.service;

import br.com.alura.forumhub.domain.Topico;
import br.com.alura.forumhub.domain.Usuario;
import br.com.alura.forumhub.domain.dto.DadosAtualizacaoTopico;
import br.com.alura.forumhub.domain.dto.DadosCadastroTopico;
import br.com.alura.forumhub.repository.CursoRepository;
import br.com.alura.forumhub.repository.TopicoRepository;
import br.com.alura.forumhub.repository.UsuarioRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class TopicoService {

    private final TopicoRepository topicoRepository;
    private final CursoRepository cursoRepository;
    private final UsuarioRepository usuarioRepository;

    public TopicoService(TopicoRepository topicoRepository, CursoRepository cursoRepository, UsuarioRepository usuarioRepository) {
        this.topicoRepository = topicoRepository;
        this.cursoRepository = cursoRepository;
        this.usuarioRepository = usuarioRepository;
    }

    @Transactional
    public Topico criar(DadosCadastroTopico dados, String emailAutor) {
        Usuario autor = usuarioRepository.findByEmail(emailAutor)
                .orElseThrow(() -> new EntityNotFoundException("Autor não encontrado"));

        var curso = cursoRepository.findByNomeIgnoreCase(dados.curso())
                .orElseThrow(() -> new EntityNotFoundException("Curso não encontrado"));

        var topico = new Topico(dados.titulo(), dados.mensagem(), autor, curso);
        return topicoRepository.save(topico);
    }

    @Transactional
    public Topico atualizar(Long id, DadosAtualizacaoTopico dados, String emailSolicitante) {
        var topico = topicoRepository.findById(id).orElseThrow(EntityNotFoundException::new);
        validarAutor(topico, emailSolicitante);
        topico.atualizar(dados.titulo(), dados.mensagem());
        return topico;
    }

    @Transactional
    public void deletar(Long id, String emailSolicitante) {
        var topico = topicoRepository.findById(id).orElseThrow(EntityNotFoundException::new);
        validarAutor(topico, emailSolicitante);
        topicoRepository.delete(topico);
    }

    private void validarAutor(Topico topico, String emailSolicitante) {
        String emailAutor = topico.getAutor().getEmail();
        if (!emailAutor.equalsIgnoreCase(emailSolicitante)) {
            throw new AccessDeniedException("Apenas o autor pode alterar/deletar este tópico.");
        }
    }
}
