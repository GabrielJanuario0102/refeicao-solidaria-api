package com.refeicaosolidaria.api.dto;

import com.refeicaosolidaria.api.domain.Solicitacao;
import com.refeicaosolidaria.api.domain.StatusSolicitacao;
import java.time.LocalDateTime;

public record SolicitacaoResposta(
    Long id, Long idDoacao, Long idInstituicao, Long idDoador,
    String nomeAlimento, Integer quantidadeSolicitada,
    Integer quantidadeDisponivel, StatusSolicitacao status,
    String motivoCancelamento, LocalDateTime dataSolicitacao
) {
    public static SolicitacaoResposta de(Solicitacao s) {
        return new SolicitacaoResposta(s.getId(), s.getDoacao().getId(),
            s.getInstituicao().getId(), s.getDoacao().getDoador().getId(),
            s.getDoacao().getNomeAlimento(), s.getQuantidadeSolicitada(),
            s.getDoacao().getQuantidadeDisponivel(), s.getStatus(),
            s.getMotivoCancelamento(), s.getDataSolicitacao());
    }
}
