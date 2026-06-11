package com.weg.EquipamentoSetor.dto.equipamentodto;

import java.math.BigDecimal;

public record EquipamentoResponseDto(
    @NotBlank String nome,
    @NotBlank String descricao,
    @NotBlank String numeroSerie,
    @NotNull BigDecimal valo,
    @NotBlank String status,
    @NotNull Long setorId
) {
    
}
