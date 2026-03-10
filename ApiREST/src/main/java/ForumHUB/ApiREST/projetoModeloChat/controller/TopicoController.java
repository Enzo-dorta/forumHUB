package ForumHUB.ApiREST.projetoModeloChat.controller;

import ForumHUB.ApiREST.projetoModeloChat.dto.DadosAtualizaTopico;
import ForumHUB.ApiREST.projetoModeloChat.dto.DadosTopico;
import ForumHUB.ApiREST.projetoModeloChat.dto.TopicoDetalhadoResponse;
import ForumHUB.ApiREST.projetoModeloChat.dto.TopicoResponse;
import ForumHUB.ApiREST.projetoModeloChat.model.Status;
import ForumHUB.ApiREST.projetoModeloChat.model.Usuario;
import ForumHUB.ApiREST.projetoModeloChat.service.TopicoService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/topicos")
public class TopicoController {

    private final TopicoService topicoService;

    public TopicoController(TopicoService topicoService) {
        this.topicoService = topicoService;
    }

    @GetMapping
    public List<TopicoResponse> listar(@RequestParam(required = false) Status status) {
        return topicoService.listar(status);
    }

    @GetMapping("/{id}")
    public TopicoDetalhadoResponse buscar(@PathVariable Long id) {
        return topicoService.buscar(id);
    }

    @PostMapping
    public ResponseEntity<TopicoResponse> criar(@RequestBody @Valid DadosTopico dados, Authentication authentication) {
        Usuario autor = (Usuario) authentication.getPrincipal();
        TopicoResponse response = topicoService.criar(dados, autor);
        URI uri = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}")
                .buildAndExpand(response.id()).toUri();
        return ResponseEntity.created(uri).body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TopicoResponse> atualizar(@PathVariable Long id, @RequestBody @Valid DadosAtualizaTopico dados) {
        return ResponseEntity.ok(topicoService.atualizar(id, dados));
    }

    @PreAuthorize("hasRole('MODERADOR') or hasRole('ADMINISTRADOR')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        topicoService.excluir(id);
        return ResponseEntity.noContent().build();
    }
}
