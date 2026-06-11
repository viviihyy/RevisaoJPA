package com.weg.EquipamentoSetor.dto.equipamentodto;

import java.math.BigDecimal;
import java.time.LocalDate;

public record EquipamentoResponseDto(
    Long id,
    String nome,
    String descricao,
    String numeroSerie,
    BigDecimal valor,
    String status,
    LocalDate dataAquisicao,
    Long setorId
) {
    
}
