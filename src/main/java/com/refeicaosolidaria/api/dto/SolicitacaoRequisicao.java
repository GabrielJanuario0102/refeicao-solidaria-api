package com.refeicaosolidaria.api.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record SolicitacaoRequisicao(
    @NotNull @Positive Long idDoacao,
    @NotNull @Positive Long idInstituicao,
    @NotNull @Positive Integer quantidadeSolicitada
) {}
