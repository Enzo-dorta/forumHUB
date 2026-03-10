package ForumHUB.ApiREST.projeto.dto;

import ForumHUB.ApiREST.projeto.model.Status;

import java.time.LocalDateTime;

public record TopicoResponse(
        Long id,
        String titulo,
        String mensagem,
        Status status,
        String curso,
        String autor,
        LocalDateTime criadoEm,
        LocalDateTime atualizadoEm,
        int totalRespostas
) {
}

