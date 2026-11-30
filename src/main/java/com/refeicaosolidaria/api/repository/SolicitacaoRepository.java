package com.refeicaosolidaria.api.repository;

import com.refeicaosolidaria.api.domain.Solicitacao;
import com.refeicaosolidaria.api.domain.StatusSolicitacao;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
import java.util.Optional;

public interface SolicitacaoRepository extends JpaRepository<Solicitacao, Long> {
    List<Solicitacao> findByStatus(StatusSolicitacao status);
    List<Solicitacao> findByInstituicao_Id(Long idInstituicao);
    List<Solicitacao> findByDoacao_Id(Long idDoacao);
    List<Solicitacao> findByInstituicao_IdAndStatus(Long idInstituicao, StatusSolicitacao status);
    List<Solicitacao> findByDoacao_IdAndStatus(Long idDoacao, StatusSolicitacao status);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select s from Solicitacao s where s.id = :id")
    Optional<Solicitacao> bloquearPorId(@Param("id") Long id);
}
