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

import com.weg.EquipamentoSetor.dto.equipamentodto.EquipamentoResponseDto;
import com.weg.EquipamentoSetor.dto.setordto.SetorCreateDto;
import com.weg.EquipamentoSetor.dto.setordto.SetorResponseDto;
import com.weg.EquipamentoSetor.dto.setordto.SetorUpdateDto;
import com.weg.EquipamentoSetor.service.SetorService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/setores")
@RequiredArgsConstructor
public class SetorController {
    
    private final SetorService setorService;

    @PostMapping
    public ResponseEntity<SetorResponseDto> create(@Valid @RequestBody SetorCreateDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED)
            .body(setorService.create(dto));
    }

    @GetMapping
    public ResponseEntity<List<SetorResponseDto>> findAll() {
        return ResponseEntity.status(HttpStatus.OK)
            .body(setorService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<SetorResponseDto> findById(@PathVariable Long id) {
        return ResponseEntity.status(HttpStatus.OK)
            .body(setorService.findById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<SetorResponseDto> update(@Valid @RequestBody SetorUpdateDto dto, @PathVariable Long id) {
        return ResponseEntity.status(HttpStatus.OK)
            .body(setorService.update(dto, id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        setorService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{setorId}/equipamentos")
    public ResponseEntity<List<EquipamentoResponseDto>> findEquipamentoBySetorId(@PathVariable Long setorId) {
        return ResponseEntity.status(HttpStatus.OK)
            .body(setorService.findEquipamentoBySetorId(setorId));
    }
}
