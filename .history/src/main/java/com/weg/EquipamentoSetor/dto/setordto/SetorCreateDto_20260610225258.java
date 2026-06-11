package com.weg.EquipamentoSetor.dto.setordto;

import jakarta.validation.constraints.NotBlank;

public record SetorCreateDto(
    @NotBlank String nome,
    @NotBlank String localizacao,
    @
) {
    
}
