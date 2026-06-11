package com.weg.EquipamentoSetor.mapper;

import org.springframework.stereotype.Component;

import com.weg.EquipamentoSetor.dto.setordto.SetorCreateDto;
import com.weg.EquipamentoSetor.dto.setordto.SetorResponseDto;
import com.weg.EquipamentoSetor.model.Setor;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class SetorMapper {

    private final EquipamentoMapper equipamentoMapper;
    
    public Setor toEntity(SetorCreateDto dto) {
        return new Setor(
            dto.nome(),
            dto.localizacao()
        );
    }

    public SetorResponseDto toResponse(Setor setor) {
        return new SetorResponseDto(
            setor.getId(),
            setor.getNome(),
            setor.getLocalizacao(),
            setor.getEquipamentos()
                .stream()
                .map(equipamentoMapper::toResponse)
                .toList()
        );
    }
}
