package com.weg.EquipamentoSetor.dto.setordto;

import java.util.List;

public record SetorResponseDto(
    Long id,
    String nome,
    String localizacao,
    List<Equi>
) {
    
}
