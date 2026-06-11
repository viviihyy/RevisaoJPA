package com.weg.EquipamentoSetor.mapper;

import org.springframework.stereotype.Component;

import com.weg.EquipamentoSetor.dto.equipamentodto.EquipamentoCreateDto;
import com.weg.EquipamentoSetor.dto.equipamentodto.EquipamentoResponseDto;
import com.weg.EquipamentoSetor.model.Equipamento;

@Component
public class EquipamentoMapper {
    
    public Equipamento toEntity (EquipamentoCreateDto dto) {
        return new Equipamento(
            dto.nome(),
            dto.descricao(),
            dto.numeroSerie(),
            dto.valor(),
            dto.status()
        );
    }

    public EquipamentoResponseDto toResponse(Equipamento equipamento) {
        return new EquipamentoResponseDto(
            equipamento.getId(),
            equipamento.getNome(),
            equipamento.getDescricao(),
            equipamento.getNumeroSerie(),
            equipamento.getValor(),
            equipamento.getStatus(),
            equipamento.getDataAquisicao(),
            equipamento.getSetor().getId()
        );
    }
}
