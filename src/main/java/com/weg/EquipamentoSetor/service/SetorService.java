package com.weg.EquipamentoSetor.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.weg.EquipamentoSetor.dto.equipamentodto.EquipamentoResponseDto;
import com.weg.EquipamentoSetor.dto.setordto.SetorCreateDto;
import com.weg.EquipamentoSetor.dto.setordto.SetorResponseDto;
import com.weg.EquipamentoSetor.dto.setordto.SetorUpdateDto;
import com.weg.EquipamentoSetor.mapper.EquipamentoMapper;
import com.weg.EquipamentoSetor.mapper.SetorMapper;
import com.weg.EquipamentoSetor.model.Setor;
import com.weg.EquipamentoSetor.repository.EquipamentoRepository;
import com.weg.EquipamentoSetor.repository.SetorRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class SetorService {
    
    private final SetorRepository setorRepository;
    private final EquipamentoRepository equipamentoRepository;
    private final SetorMapper setorMapper;
    private final EquipamentoMapper equipamentoMapper;

    public SetorResponseDto create(SetorCreateDto dto) {
        if (setorRepository.existsByNome(dto.nome())) {
            throw new RuntimeException("Já existe um setor com esse nome!");
        }

        Setor setor = setorMapper.toEntity(dto);
        return setorMapper.toResponse(setorRepository.save(setor));
    }

    public List<SetorResponseDto> findAll() {
        return setorRepository.findAll()
            .stream()
            .map(setorMapper::toResponse)
            .toList();
    }

    public SetorResponseDto findById(Long id) {
        Setor setor = setorRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Setor não encontrado!"));
        
        return setorMapper.toResponse(setor);
    }

    public SetorResponseDto update(SetorUpdateDto dto, Long id) {
        Setor setor = setorRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Setor não encontrado!"));
        
        setor.setNome(dto.nome());
        setor.setLocalizacao(dto.localizacao());

        return setorMapper.toResponse(setorRepository.save(setor));
    }

    public void delete(Long id) {
        Setor setor = setorRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Setor não encontrado!"));
        setorRepository.delete(setor);
    }

    public List<EquipamentoResponseDto> findEquipamentoBySetorId(Long setorId) {
        setorRepository.findById(setorId)
            .orElseThrow(() -> new RuntimeException("Setor não encontrado!"));

        return equipamentoRepository.findEquipamentoBySetorId(setorId)
            .stream()
            .map(equipamentoMapper::toResponse)
            .toList();
    }
}
