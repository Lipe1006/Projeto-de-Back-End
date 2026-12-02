package br.com.pwbe.doauniforme.repository;

import br.com.pwbe.doauniforme.model.StatusUniforme;
import br.com.pwbe.doauniforme.model.Uniforme;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface UniformeRepository extends JpaRepository<Uniforme, Long> {

    @Query("SELECT u FROM Uniforme u WHERE " +
           "(:escola IS NULL OR :escola = '' OR LOWER(u.escola) LIKE LOWER(CONCAT('%', :escola, '%'))) AND " +
           "(:tipo IS NULL OR :tipo = '' OR LOWER(u.tipo) LIKE LOWER(CONCAT('%', :tipo, '%'))) AND " +
           "(:tamanho IS NULL OR :tamanho = '' OR LOWER(u.tamanho) = LOWER(:tamanho)) AND " +
           "(:status IS NULL OR u.status = :status)")
    List<Uniforme> filtrar(@Param("escola") String escola,
                           @Param("tipo") String tipo,
                           @Param("tamanho") String tamanho,
                           @Param("status") StatusUniforme status);
}
