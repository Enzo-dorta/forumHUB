package ForumHUB.ApiREST.projetoModeloChat.dto;

import ForumHUB.ApiREST.projetoModeloChat.model.Status;

import java.time.LocalDateTime;
import java.util.List;

public record TopicoDetalhadoResponse(
        Long id,
        String titulo,
        String mensagem,
        Status status,
        String curso,
        String autor,
        LocalDateTime criadoEm,
        LocalDateTime atualizadoEm,
        List<RespostaResponse> respostas
) {
}

