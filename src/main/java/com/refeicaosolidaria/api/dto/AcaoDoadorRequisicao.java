package com.refeicaosolidaria.api.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record AcaoDoadorRequisicao(@NotNull @Positive Long idDoador, String motivo) {}
