package com.weg.EquipamentoSetor.dto.equipamentodto;

import java.math.BigDecimal;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record EquipamentoCreateDto(
    @NotBlank String nome,
    @NotBlank String descricao,
    @NotBlank String numeroSerie,
    @NotNull BigDecimal valo,
    @NotBlank String status,
    @NotNull Long setorId
) {
    
}
