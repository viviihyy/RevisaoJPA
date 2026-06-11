package com.weg.EquipamentoSetor.dto.equipamentodto;

import java.math.BigDecimal;

public record EquipamentoResponseDto(
    String nome,
    String descricao,
    String numeroSerie,
    BigDecimal valo,
    @NotBlank String status,
    @NotNull Long setorId
) {
    
}
