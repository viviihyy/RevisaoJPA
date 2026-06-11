package com.weg.EquipamentoSetor.dto.setordto;

import jakarta.validation.constraints.NotBlank;

public record SetorUpdateDto(
    @NotBlank String nome,
    @NotBlank String localizacao
) {
    
}
