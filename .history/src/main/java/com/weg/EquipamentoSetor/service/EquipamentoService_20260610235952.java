package com.weg.EquipamentoSetor.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.weg.EquipamentoSetor.dto.equipamentodto.EquipamentoCreateDto;
import com.weg.EquipamentoSetor.dto.equipamentodto.EquipamentoResponseDto;
import com.weg.EquipamentoSetor.dto.equipamentodto.EquipamentoUpdateDto;
import com.weg.EquipamentoSetor.mapper.EquipamentoMapper;
import com.weg.EquipamentoSetor.model.Equipamento;
import com.weg.EquipamentoSetor.model.Setor;
import com.weg.EquipamentoSetor.projection.RelatorioProjection;
import com.weg.EquipamentoSetor.repository.EquipamentoRepository;
import com.weg.EquipamentoSetor.repository.SetorRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EquipamentoService {
    
    private final EquipamentoRepository equipamentoRepository;
    private final SetorRepository setorRepository;
    private final EquipamentoMapper equipamentoMapper;

    public EquipamentoResponseDto create(EquipamentoCreateDto dto) {
        Setor setor = setorRepository.findById(dto.setorId())
            .orElseThrow(() -> new RuntimeException("Setor não encontrado!"));

        if (equipamentoRepository.existsByNumeroSerie(dto.numeroSerie())) {
            throw new RuntimeException("Há um equipamento já cadastrado nesse numero de série");
        }

        Equipamento equipamento = equipamentoMapper.toEntity(dto);
        equipamento.setDataAquisicao(LocalDate.now());
        equipamento.setSetor(setor);

        return equipamentoMapper.toResponse(equipamentoRepository.save(equipamento));
    }

    public List<EquipamentoResponseDto> findAll() {
        return equipamentoRepository.findAll()
            .stream()
            .map(equipamentoMapper::toResponse)
            .toList();
    }

    public EquipamentoResponseDto findById(Long id) {
        Equipamento equipamento = equipamentoRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Equipamento não encontrado!"));

        return equipamentoMapper.toResponse(equipamento);
    }

    public EquipamentoResponseDto update(EquipamentoUpdateDto dto, Long id) {
        Equipamento equipamento = equipamentoRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Equipamento não encontrado!"));

        equipamento.setNome(dto.nome());
        equipamento.setDescricao(dto.descricao());
        equipamento.setNumeroSerie(dto.numeroSerie());
        equipamento.setValor(dto.valor());
        equipamento.setStatus(dto.status());

        return equipamentoMapper.toResponse(equipamentoRepository.save(equipamento));
    }

    public void delete(Long id) {
        Equipamento equipamento = equipamentoRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Equipamento não encontrado!"));
        equipamentoRepository.delete(equipamento);
    }

    public List<RelatorioProjection> relatorio() {
        return equipamentoRepository.relatorioEquipamento();
    }
    
}
