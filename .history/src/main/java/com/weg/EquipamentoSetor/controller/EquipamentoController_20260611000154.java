package com.weg.EquipamentoSetor.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.weg.EquipamentoSetor.dto.equipamentodto.EquipamentoCreateDto;
import com.weg.EquipamentoSetor.dto.equipamentodto.EquipamentoResponseDto;
import com.weg.EquipamentoSetor.dto.equipamentodto.EquipamentoUpdateDto;
import com.weg.EquipamentoSetor.projection.RelatorioProjection;
import com.weg.EquipamentoSetor.service.EquipamentoService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/equipamentos")
@RequiredArgsConstructor
public class EquipamentoController {
    
    private final EquipamentoService equipamentoService;

    @PostMapping
    public ResponseEntity<EquipamentoResponseDto> create(@Valid @RequestBody EquipamentoCreateDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED)
            .body(equipamentoService.create(dto));
    }

    @GetMapping
    public ResponseEntity<List<EquipamentoResponseDto>> findAll() {
        return ResponseEntity.status(HttpStatus.OK)
            .body(equipamentoService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<EquipamentoResponseDto> findById(@PathVariable Long id) {
        return ResponseEntity.status(HttpStatus.OK)
            .body(equipamentoService.findById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<EquipamentoResponseDto> update(@Valid @RequestBody EquipamentoUpdateDto dto, @PathVariable Long id) {
        return ResponseEntity.status(HttpStatus.OK)
            .body(equipamentoService.update(dto, id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        equipamentoService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/relatorio")
    public ResponseEntity<List<RelatorioProjection>> relatorio() {
        return ResponseEntity.status(HttpStatus.OK)
            .body(equipamentoService.relatorio());
    }
}
