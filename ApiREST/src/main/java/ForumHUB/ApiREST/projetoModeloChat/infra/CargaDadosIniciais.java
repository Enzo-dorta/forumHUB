package ForumHUB.ApiREST.projetoModeloChat.infra;

import ForumHUB.ApiREST.projetoModeloChat.model.Categoria;
import ForumHUB.ApiREST.projetoModeloChat.model.Curso;
import ForumHUB.ApiREST.projetoModeloChat.model.Perfil;
import ForumHUB.ApiREST.projetoModeloChat.model.Status;
import ForumHUB.ApiREST.projetoModeloChat.model.Topico;
import ForumHUB.ApiREST.projetoModeloChat.model.Usuario;
import ForumHUB.ApiREST.projetoModeloChat.repository.CursoRepository;
import ForumHUB.ApiREST.projetoModeloChat.repository.TopicoRepository;
import ForumHUB.ApiREST.projetoModeloChat.repository.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class CargaDadosIniciais implements CommandLineRunner {

    private final CursoRepository cursoRepository;
    private final UsuarioRepository usuarioRepository;
    private final TopicoRepository topicoRepository;
    private final PasswordEncoder passwordEncoder;

    public CargaDadosIniciais(CursoRepository cursoRepository,
                              UsuarioRepository usuarioRepository,
                              TopicoRepository topicoRepository,
                              PasswordEncoder passwordEncoder) {
        this.cursoRepository = cursoRepository;
        this.usuarioRepository = usuarioRepository;
        this.topicoRepository = topicoRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        if (cursoRepository.count() == 0) {
            List<Curso> cursos = List.of(
                    new Curso("Java Básico", Categoria.DEV_TECH),
                    new Curso("Spring Boot Avançado", Categoria.DEV_TECH),
                    new Curso("Comunicação em Equipes", Categoria.NEGOCIOS)
            );
            cursoRepository.saveAll(cursos);
        }

        if (usuarioRepository.count() == 0) {
            List<Usuario> usuarios = List.of(
                    new Usuario("Aluno Fórum", "aluno", passwordEncoder.encode("aluno123"), Perfil.ALUNO),
                    new Usuario("Moderador Fórum", "moderador", passwordEncoder.encode("mod123"), Perfil.MODERADOR),
                    new Usuario("Admin Fórum", "admin", passwordEncoder.encode("admin123"), Perfil.ADMINISTRADOR)
            );
            usuarioRepository.saveAll(usuarios);
        }

        if (topicoRepository.count() == 0) {
            Curso curso = cursoRepository.findByNome("Java Básico")
                    .orElseThrow(() -> new IllegalStateException("Curso base não encontrado"));
            Usuario autor = usuarioRepository.findByLogin("aluno")
                    .orElseThrow(() -> new IllegalStateException("Usuário base não encontrado"));
            Topico topico = new Topico("Erro de NullPointer", "Ao inicializar o controller recebo NullPointer de um bean", curso, autor);
            topico.setStatus(Status.ABERTO);
            topicoRepository.save(topico);
        }
    }
}
