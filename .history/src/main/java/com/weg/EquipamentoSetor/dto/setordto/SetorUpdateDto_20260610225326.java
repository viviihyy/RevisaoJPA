package com.weg.EquipamentoSetor.dto.setordto;

public record SetorUpdateDto(
    @NotBlank String nome,
    @NotBlank String localizacao
) {
    
}
