package com.refeicaosolidaria.api.repository;

import com.refeicaosolidaria.api.domain.Doacao;
import com.refeicaosolidaria.api.domain.StatusDoacao;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import jakarta.persistence.LockModeType;
import java.util.List;
import java.util.Optional;

public interface DoacaoRepository extends JpaRepository<Doacao, Long> {
    List<Doacao> findByStatus(StatusDoacao status);
    List<Doacao> findByDoador_Id(Long idDoador);
    List<Doacao> findByDoador_IdAndStatus(Long idDoador, StatusDoacao status);

    // Serializa aprovações concorrentes sobre a mesma doação dentro da transação.
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select d from Doacao d where d.id = :id")
    Optional<Doacao> bloquearPorId(@Param("id") Long id);
}
