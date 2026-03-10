package ForumHUB.ApiREST.projetoModeloChat.repository;

import ForumHUB.ApiREST.projetoModeloChat.model.Resposta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RespostaRepository extends JpaRepository<Resposta, Long> {
}

