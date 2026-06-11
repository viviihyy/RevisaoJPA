package com.weg.EquipamentoSetor.dto.equipamentodto;

import java.math.BigDecimal;

public record EquipamentoResponseDto(
    Long id,
    String nome,
    String descricao,
    String numeroSerie,
    BigDecimal valo,
    String status,
    Long setorId
) {
    
}
