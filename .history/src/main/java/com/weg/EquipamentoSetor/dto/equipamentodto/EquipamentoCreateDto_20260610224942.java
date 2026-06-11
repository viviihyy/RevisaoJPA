package com.weg.EquipamentoSetor.dto.equipamentodto;

import jakarta.validation.constraints.NotBlank;

public record EquipamentoCreateDto(
    @NotBlank String nome,
    @NotBlank String descricao,
    @NotBlank String numeroSerie,
    
) {
    
}
