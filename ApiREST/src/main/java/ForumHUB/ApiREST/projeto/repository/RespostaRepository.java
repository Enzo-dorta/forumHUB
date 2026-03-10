package ForumHUB.ApiREST.projeto.repository;

import ForumHUB.ApiREST.projeto.model.Resposta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RespostaRepository extends JpaRepository<Resposta, Long> {
}

