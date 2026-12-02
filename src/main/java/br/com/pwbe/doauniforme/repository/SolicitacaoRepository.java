package br.com.pwbe.doauniforme.repository;

import br.com.pwbe.doauniforme.model.Solicitacao;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface SolicitacaoRepository extends JpaRepository<Solicitacao, Long> {
    List<Solicitacao> findByUniformeId(Long uniformeId);
}
