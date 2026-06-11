package com.weg.EquipamentoSetor.dto.equipamentodto;

import java.math.BigDecimal;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record EquipamentoUpdateDto(
    @NotBlank String nome,
    @NotBlank String descricao,
    @NotBlank String numeroSerie,
    @NotNull BigDecimal valor,
    @NotBlank String status
) {
    
}
