package ForumHUB.ApiREST.projetoModeloChat.dto;

import ForumHUB.ApiREST.projetoModeloChat.model.Status;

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

