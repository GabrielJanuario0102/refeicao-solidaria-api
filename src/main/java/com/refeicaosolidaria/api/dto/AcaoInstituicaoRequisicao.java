package com.refeicaosolidaria.api.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record AcaoInstituicaoRequisicao(@NotNull @Positive Long idInstituicao, String motivo) {}
