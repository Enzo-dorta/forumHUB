package ForumHUB.ApiREST.projetoModeloChat.repository;

import ForumHUB.ApiREST.projetoModeloChat.model.Status;
import ForumHUB.ApiREST.projetoModeloChat.model.Topico;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TopicoRepository extends JpaRepository<Topico, Long> {

    @EntityGraph(attributePaths = {"respostas", "autor", "curso"})
    Optional<Topico> findById(Long id);

    List<Topico> findAllByStatus(Status status);
}

