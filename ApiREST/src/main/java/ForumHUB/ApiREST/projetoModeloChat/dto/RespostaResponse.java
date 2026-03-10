package ForumHUB.ApiREST.projetoModeloChat.dto;

import ForumHUB.ApiREST.projetoModeloChat.model.Status;

import java.time.LocalDateTime;

public record RespostaResponse(
        Long id,
        String mensagem,
        String autor,
        LocalDateTime criadoEm,
        Status status
) {
}

