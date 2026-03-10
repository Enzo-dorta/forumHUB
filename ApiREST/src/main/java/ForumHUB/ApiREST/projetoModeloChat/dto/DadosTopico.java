package ForumHUB.ApiREST.projetoModeloChat.dto;

import ForumHUB.ApiREST.projetoModeloChat.model.Status;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record DadosTopico(
        @NotBlank @Size(max = 100) String titulo,
        @NotBlank @Size(max = 4000) String mensagem,
        @NotNull Long cursoId,
        Status status
) {
}

