package ForumHUB.ApiREST.projeto.dto;

import ForumHUB.ApiREST.projeto.model.Status;

import java.time.LocalDateTime;

public record RespostaResponse(
        Long id,
        String mensagem,
        String autor,
        LocalDateTime criadoEm,
        Status status
) {
}

