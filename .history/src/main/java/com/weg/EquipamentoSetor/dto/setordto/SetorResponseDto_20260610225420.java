package com.weg.EquipamentoSetor.dto.setordto;

import java.util.List;

import com.weg.EquipamentoSetor.dto.equipamentodto.EquipamentoResponseDto;

public record SetorResponseDto(
    Long id,
    String nome,
    String localizacao,
    List<EquipamentoResponseDto> equipamentos
) {
    
}
