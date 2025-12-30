package br.com.alura.forumhub.domain.dto;

import br.com.alura.forumhub.domain.Topico;
import java.time.LocalDateTime;

public record DadosListagemTopico(
        Long id,
        String titulo,
        String autor,
        String curso,
        LocalDateTime dataCriacao,
        String status
) {
    public DadosListagemTopico(Topico topico) {
        this(
                topico.getId(),
                topico.getTitulo(),
                topico.getAutor().getNome(),
                topico.getCurso().getNome(),
                topico.getDataCriacao(),
                topico.getStatus().name()
        );
    }
}
