package ForumHUB.ApiREST.projetoModeloChat.service;

import ForumHUB.ApiREST.projetoModeloChat.dto.DadosAtualizaTopico;
import ForumHUB.ApiREST.projetoModeloChat.dto.DadosTopico;
import ForumHUB.ApiREST.projetoModeloChat.dto.RespostaResponse;
import ForumHUB.ApiREST.projetoModeloChat.dto.TopicoDetalhadoResponse;
import ForumHUB.ApiREST.projetoModeloChat.dto.TopicoResponse;
import ForumHUB.ApiREST.projetoModeloChat.model.Curso;
import ForumHUB.ApiREST.projetoModeloChat.model.Resposta;
import ForumHUB.ApiREST.projetoModeloChat.model.Status;
import ForumHUB.ApiREST.projetoModeloChat.model.Topico;
import ForumHUB.ApiREST.projetoModeloChat.model.Usuario;
import ForumHUB.ApiREST.projetoModeloChat.repository.CursoRepository;
import ForumHUB.ApiREST.projetoModeloChat.repository.TopicoRepository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class TopicoService {

    private final TopicoRepository topicoRepository;
    private final CursoRepository cursoRepository;

    public TopicoService(TopicoRepository topicoRepository, CursoRepository cursoRepository) {
        this.topicoRepository = topicoRepository;
        this.cursoRepository = cursoRepository;
    }

    @Transactional(readOnly = true)
    public List<TopicoResponse> listar(Status status) {
        List<Topico> topicos = status == null ? topicoRepository.findAll() : topicoRepository.findAllByStatus(status);
        return topicos.stream().map(this::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public TopicoDetalhadoResponse buscar(Long id) {
        Topico topico = topicoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Tópico não encontrado"));
        List<RespostaResponse> respostas = topico.getRespostas().stream()
                .map(this::toResposta)
                .toList();
        return new TopicoDetalhadoResponse(
                topico.getId(),
                topico.getTitulo(),
                topico.getMensagem(),
                topico.getStatus(),
                topico.getCurso().getNome(),
                topico.getAutor().getNome(),
                topico.getDataCriacao(),
                topico.getDataAtualizacao(),
                respostas
        );
    }

    @Transactional
    public TopicoResponse criar(DadosTopico dados, Usuario autor) {
        Curso curso = cursoRepository.findById(dados.cursoId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Curso não encontrado"));
        Status status = dados.status() == null ? Status.ABERTO : dados.status();
        Topico topico = new Topico(dados.titulo(), dados.mensagem(), curso, autor);
        topico.setStatus(status);
        Topico salvo = topicoRepository.save(topico);
        return toResponse(salvo);
    }

    @Transactional
    public TopicoResponse atualizar(Long id, DadosAtualizaTopico dados) {
        Topico topico = topicoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Tópico não encontrado"));
        Curso curso = cursoRepository.findById(dados.cursoId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Curso não encontrado"));
        topico.atualizar(dados.titulo(), dados.mensagem(), curso, dados.status());
        return toResponse(topico);
    }

    @Transactional
    public void excluir(Long id) {
        if (!topicoRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Tópico não encontrado");
        }
        topicoRepository.deleteById(id);
    }

    private TopicoResponse toResponse(Topico topico) {
        return new TopicoResponse(
                topico.getId(),
                topico.getTitulo(),
                topico.getMensagem(),
                topico.getStatus(),
                topico.getCurso().getNome(),
                topico.getAutor().getNome(),
                topico.getDataCriacao(),
                topico.getDataAtualizacao(),
                topico.getRespostas().size()
        );
    }

    private RespostaResponse toResposta(Resposta resposta) {
        return new RespostaResponse(
                resposta.getId(),
                resposta.getMensagem(),
                resposta.getAutor().getNome(),
                resposta.getDataCriacao(),
                resposta.getStatus()
        );
    }
}

