package com.weg.EquipamentoSetor.controller;

import org.apache.catalina.connector.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.weg.EquipamentoSetor.dto.equipamentodto.EquipamentoCreateDto;
import com.weg.EquipamentoSetor.dto.equipamentodto.EquipamentoResponseDto;
import com.weg.EquipamentoSetor.service.EquipamentoService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/equipamentos")
@RequiredArgsConstructor
public class EquipamentoController {
    
    private final EquipamentoService equipamentoService;

    public ResponseEntity<EquipamentoResponseDto> create(EquipamentoCreateDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED)
            .body(equipamentoService.create(dto));
    }
}
