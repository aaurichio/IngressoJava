package br.com.etechoracio.ingresso.repository;

import br.com.etechoracio.ingresso.entity.Filme;
import br.com.etechoracio.ingresso.entity.Sala;
import br.com.etechoracio.ingresso.entity.Sessao;
import br.com.etechoracio.ingresso.enums.SimNaoEnum;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDateTime;
import java.util.List;

public interface SalaRepository extends JpaRepository<Sala, Long> {
    @Query("SELECT sa FROM Sala sa join fetch s.sessao WHERE s.sessao.id = :idFilme" +
            " AND s.data >= :date AND s.dataExclusao IS NULL")
    List<Sala> findByIdSessao(Long idSessao,
                               LocalDateTime date);

    List<Sala> findByIdSessaoAndDataExclusaoIsNull(SimNaoEnum emCartaz);
}
